package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.StaffJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffJpaRepository extends JpaRepository<StaffJpaEntity, Long> {
    boolean existsByEmail(String email);
}
