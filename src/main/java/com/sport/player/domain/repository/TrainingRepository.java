package com.sport.player.domain.repository;
import com.sport.player.domain.model.TrainingSession;
import java.util.List;
public interface TrainingRepository {
    TrainingSession save(TrainingSession session);
    List<TrainingSession> findByPlayerId(Long playerId);
    long countHighIntensityByPlayerAndWeek(Long playerId, java.time.LocalDateTime date); // For the business rule
}