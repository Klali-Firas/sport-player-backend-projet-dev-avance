package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.PlayerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerJpaRepository extends JpaRepository<PlayerJpaEntity, Long> {
}