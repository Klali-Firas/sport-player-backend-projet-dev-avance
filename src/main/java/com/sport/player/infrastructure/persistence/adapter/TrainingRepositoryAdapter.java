package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Intensity;
import com.sport.player.domain.model.TrainingSession;
import com.sport.player.domain.repository.TrainingRepository;
import com.sport.player.infrastructure.persistence.entity.TrainingJpaEntity;
import com.sport.player.infrastructure.persistence.repository.TrainingJpaRepository;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Component
public class TrainingRepositoryAdapter implements TrainingRepository {
    private final TrainingJpaRepository jpaRepository;

    public TrainingRepositoryAdapter(TrainingJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public TrainingSession save(TrainingSession session) {
        TrainingJpaEntity entity = mapToEntity(session);
        return mapToDomain(jpaRepository.save(entity));
    }

    @Override
    public List<TrainingSession> findByPlayerId(Long playerId) {
        return jpaRepository.findByPlayerId(playerId).stream()
                .map(this::mapToDomain)
                .toList();
    }

    @Override
    public long countHighIntensityByPlayerAndWeek(Long playerId, LocalDateTime date) {
        if (date == null) {
            return 0;
        }
        LocalDateTime weekStart = date.toLocalDate()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .atStartOfDay();
        LocalDateTime weekEnd = weekStart.plusWeeks(1);
        return jpaRepository.countByPlayerIdAndIntensityAndScheduledDateBetween(
                playerId, Intensity.HIGH, weekStart, weekEnd);
    }

    private TrainingJpaEntity mapToEntity(TrainingSession session) {
        TrainingJpaEntity entity = new TrainingJpaEntity();
        entity.setId(session.getId());
        entity.setPlayerId(session.getPlayerId());
        entity.setType(session.getType());
        entity.setIntensity(session.getIntensity());
        entity.setDurationMinutes(session.getDurationMinutes());
        entity.setScheduledDate(session.getScheduledDate());
        entity.setNotes(session.getNotes());
        return entity;
    }

    private TrainingSession mapToDomain(TrainingJpaEntity entity) {
        return new TrainingSession(
                entity.getId(),
                entity.getPlayerId(),
                entity.getType(),
                entity.getIntensity(),
                entity.getDurationMinutes(),
                entity.getScheduledDate(),
                entity.getNotes());
    }
}
