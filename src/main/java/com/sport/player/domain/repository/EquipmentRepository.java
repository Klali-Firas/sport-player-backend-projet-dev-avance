package com.sport.player.domain.repository;

import com.sport.player.domain.model.Equipment;
import java.util.List;
import java.util.Optional;

public interface EquipmentRepository {
    Equipment save(Equipment item);
    Optional<Equipment> findById(Long id);
    List<Equipment> findAll();
    long count();
    void deleteById(Long id);
    boolean existsByFacilityId(Long facilityId);
}
