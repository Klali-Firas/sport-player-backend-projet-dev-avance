package com.sport.player.domain.repository;

import com.sport.player.domain.model.Regulation;
import java.util.List;
import java.util.Optional;

public interface RegulationRepository {
    Regulation save(Regulation item);
    Optional<Regulation> findById(Long id);
    List<Regulation> findAll();
    long count();
    void deleteById(Long id);
}
