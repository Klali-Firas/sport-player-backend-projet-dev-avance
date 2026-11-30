package com.sport.player.application.service;

import com.sport.player.application.dto.SportCategoryRequest;
import com.sport.player.application.exception.BusinessRuleException;
import com.sport.player.domain.model.SportCategory;
import com.sport.player.domain.repository.SportCategoryRepository;
import com.sport.player.domain.repository.TeamRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class SportCategoryApplicationServiceTest {
    private final SportCategoryRepository categories = mock(SportCategoryRepository.class);
    private final TeamRepository teams = mock(TeamRepository.class);
    private final SportCategoryApplicationService service = new SportCategoryApplicationService(categories, teams);

    @Test
    void cannotDeleteCategoryReferencedByTeam() {
        when(categories.findById(7L)).thenReturn(Optional.of(new SportCategory(7L, "Football", null)));
        when(teams.existsBySportCategoryId(7L)).thenReturn(true);

        assertThrows(BusinessRuleException.class, () -> service.delete(7L));
        verify(categories, never()).deleteById(7L);
    }

    @Test
    void rejectsDuplicateCategoryNames() {
        when(categories.existsByName("Football")).thenReturn(true);

        assertThrows(BusinessRuleException.class,
                () -> service.create(new SportCategoryRequest("Football", null)));
        verify(categories, never()).save(any());
    }
}
