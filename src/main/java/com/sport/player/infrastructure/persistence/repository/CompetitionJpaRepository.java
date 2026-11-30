package com.sport.player.infrastructure.persistence.repository;

import com.sport.player.infrastructure.persistence.entity.CompetitionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetitionJpaRepository extends JpaRepository<CompetitionJpaEntity, Long> {

    // FIX: Changed to nativeQuery = true and used table name 'competition_registration'
    @Query(value = "SELECT COUNT(*) > 0 FROM competition_registration WHERE competition_id = :compId AND team_id = :teamId", nativeQuery = true)
    boolean existsByCompetitionIdAndTeamId(@Param("compId") Long compId, @Param("teamId") Long teamId);

    @Modifying
    @Query(value = "INSERT INTO competition_registration (competition_id, team_id) VALUES (:compId, :teamId)", nativeQuery = true)
    void registerTeam(@Param("compId") Long compId, @Param("teamId") Long teamId);
}