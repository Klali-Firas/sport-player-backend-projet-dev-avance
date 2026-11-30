package com.sport.player.domain.repository;

import com.sport.player.domain.model.Competition;
import java.util.List;
import java.util.Optional;

public interface CompetitionRepository {
    Competition save(Competition competition);
    Optional<Competition> findById(Long id);
    List<Competition> findAll();
    void registerTeam(Long competitionId, Long teamId);
    boolean isTeamRegistered(Long competitionId, Long teamId);
}