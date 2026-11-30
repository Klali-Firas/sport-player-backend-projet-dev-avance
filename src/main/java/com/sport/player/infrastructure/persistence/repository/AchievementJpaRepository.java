package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.AchievementJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AchievementJpaRepository extends JpaRepository<AchievementJpaEntity, Long> {
}
