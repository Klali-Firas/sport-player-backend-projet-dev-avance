package com.sport.player.domain.repository;

import com.sport.player.domain.model.Achievement;
import java.util.List;
import java.util.Optional;

public interface AchievementRepository {
    Achievement save(Achievement item);
    Optional<Achievement> findById(Long id);
    List<Achievement> findAll();
    long count();
    void deleteById(Long id);
}
