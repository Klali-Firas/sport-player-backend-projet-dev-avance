package com.sport.player.domain.repository;

import com.sport.player.domain.model.Team;
import java.util.List;
import java.util.Optional;

public interface TeamRepository {
    Team save(Team team);
    Optional<Team> findById(Long id);
    List<Team> findAll();
    long count();
    boolean existsBySportCategoryId(Long sportCategoryId);
}