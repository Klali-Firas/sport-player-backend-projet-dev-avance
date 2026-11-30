package com.sport.player.domain.service;

import com.sport.player.application.exception.BusinessRuleException;
import com.sport.player.application.exception.ResourceNotFoundException;
import com.sport.player.domain.model.Competition;
import com.sport.player.domain.repository.CompetitionRepository;
import org.springframework.stereotype.Service; // Wait! Domain services shouldn't have Spring annotations if we are strict, but for transaction management in App layer it's okay. Let's keep it pure.
import java.time.LocalDate;

public class CompetitionRegistrationService {

    private final CompetitionRepository repository;

    public CompetitionRegistrationService(CompetitionRepository repository) {
        this.repository = repository;
    }

    // THE BUSINESS RULE
    public void registerTeamToCompetition(Long competitionId, Long teamId) {
        Competition competition = repository.findById(competitionId)
                .orElseThrow(() -> new ResourceNotFoundException("Competition not found"));

        if (repository.isTeamRegistered(competitionId, teamId)) {
            throw new BusinessRuleException("Team is already registered for this competition.");
        }

        if (competition.getStartDate().isBefore(LocalDate.now())) {
            throw new BusinessRuleException("Cannot register: The competition has already started.");
        }

        repository.registerTeam(competitionId, teamId);
    }
}