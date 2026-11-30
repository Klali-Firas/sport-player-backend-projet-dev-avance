package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.domain.model.Intensity;
import com.sport.player.infrastructure.persistence.entity.TrainingJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TrainingJpaRepository extends JpaRepository<TrainingJpaEntity, Long> {
    List<TrainingJpaEntity> findByPlayerId(Long playerId);

    @Query("""
            select count(t)
            from TrainingJpaEntity t
            where t.playerId = :playerId
              and t.intensity = :intensity
              and t.scheduledDate >= :weekStart
              and t.scheduledDate < :weekEnd
            """)
    long countByPlayerIdAndIntensityAndScheduledDateBetween(
            @Param("playerId") Long playerId,
            @Param("intensity") Intensity intensity,
            @Param("weekStart") LocalDateTime weekStart,
            @Param("weekEnd") LocalDateTime weekEnd);
}
