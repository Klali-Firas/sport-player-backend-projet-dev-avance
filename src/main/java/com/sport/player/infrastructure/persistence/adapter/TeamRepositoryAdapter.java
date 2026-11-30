package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Team;
import com.sport.player.domain.repository.TeamRepository;
import com.sport.player.infrastructure.persistence.entity.TeamJpaEntity;
import com.sport.player.infrastructure.persistence.repository.TeamJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TeamRepositoryAdapter implements TeamRepository {

    private final TeamJpaRepository jpaRepository;

    public TeamRepositoryAdapter(TeamJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Team save(Team team) {
        TeamJpaEntity entity = mapToEntity(team);
        return mapToDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Team> findById(Long id) {
        return jpaRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Team> findAll() {
        return jpaRepository.findAll().stream().map(this::mapToDomain).toList();
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    @Override
    public boolean existsBySportCategoryId(Long sportCategoryId) {
        return jpaRepository.existsBySportCategoryId(sportCategoryId);
    }

    private TeamJpaEntity mapToEntity(Team team) {
        TeamJpaEntity entity = new TeamJpaEntity();
        entity.setId(team.getId());
        entity.setName(team.getName());
        entity.setSportCategoryId(team.getSportCategoryId());
        return entity;
    }

    private Team mapToDomain(TeamJpaEntity entity) {
        Team team = new Team();
        team.setId(entity.getId());
        team.setName(entity.getName());
        team.setSportCategoryId(entity.getSportCategoryId());
        return team;
    }
}