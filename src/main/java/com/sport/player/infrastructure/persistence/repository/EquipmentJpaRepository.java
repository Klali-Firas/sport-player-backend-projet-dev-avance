package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.EquipmentJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentJpaRepository extends JpaRepository<EquipmentJpaEntity, Long> {
    boolean existsByFacilityId(Long facilityId);
}
