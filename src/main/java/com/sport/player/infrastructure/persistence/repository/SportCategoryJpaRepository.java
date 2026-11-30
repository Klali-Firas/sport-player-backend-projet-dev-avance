package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.SportCategoryJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SportCategoryJpaRepository extends JpaRepository<SportCategoryJpaEntity, Long> {
    boolean existsByName(String name);
}
