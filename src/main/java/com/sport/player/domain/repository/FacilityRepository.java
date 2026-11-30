package com.sport.player.domain.repository;

import com.sport.player.domain.model.Facility;
import java.util.List;
import java.util.Optional;

public interface FacilityRepository {
    Facility save(Facility item);
    Optional<Facility> findById(Long id);
    List<Facility> findAll();
    long count();
    void deleteById(Long id);
}
