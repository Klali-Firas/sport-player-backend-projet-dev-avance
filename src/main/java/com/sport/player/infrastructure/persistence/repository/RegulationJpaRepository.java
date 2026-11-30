package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.RegulationJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegulationJpaRepository extends JpaRepository<RegulationJpaEntity, Long> {
}
