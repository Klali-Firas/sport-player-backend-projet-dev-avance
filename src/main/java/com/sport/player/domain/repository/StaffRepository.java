package com.sport.player.domain.repository;

import com.sport.player.domain.model.Staff;
import java.util.List;
import java.util.Optional;

public interface StaffRepository {
    Staff save(Staff item);
    Optional<Staff> findById(Long id);
    List<Staff> findAll();
    long count();
    void deleteById(Long id);
    boolean existsByEmail(String value);
}
