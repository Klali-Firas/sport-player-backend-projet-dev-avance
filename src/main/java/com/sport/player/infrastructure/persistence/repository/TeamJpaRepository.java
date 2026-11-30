package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.TeamJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamJpaRepository extends JpaRepository<TeamJpaEntity, Long> {
    boolean existsBySportCategoryId(Long sportCategoryId);
}