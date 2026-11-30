package com.sport.player.domain.repository;

import com.sport.player.domain.model.SportCategory;
import java.util.List;
import java.util.Optional;

public interface SportCategoryRepository {
    SportCategory save(SportCategory item);
    Optional<SportCategory> findById(Long id);
    List<SportCategory> findAll();
    long count();
    void deleteById(Long id);
    boolean existsByName(String value);
}
