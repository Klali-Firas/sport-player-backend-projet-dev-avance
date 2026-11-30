package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Competition;
import com.sport.player.domain.repository.CompetitionRepository;
import com.sport.player.infrastructure.persistence.entity.CompetitionJpaEntity;
import com.sport.player.infrastructure.persistence.repository.CompetitionJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class CompetitionRepositoryAdapter implements CompetitionRepository {
    private final CompetitionJpaRepository jpaRepo;

    public CompetitionRepositoryAdapter(CompetitionJpaRepository jpaRepo) { this.jpaRepo = jpaRepo; }

    @Override public Competition save(Competition c) {
        CompetitionJpaEntity e = new CompetitionJpaEntity();
        e.setName(c.getName()); e.setStartDate(c.getStartDate()); e.setEndDate(c.getEndDate()); e.setType(c.getType());
        CompetitionJpaEntity saved = jpaRepo.save(e);
        return mapToDomain(saved);
    }
    @Override public Optional<Competition> findById(Long id) { return jpaRepo.findById(id).map(this::mapToDomain); }
    @Override public List<Competition> findAll() { return jpaRepo.findAll().stream().map(this::mapToDomain).toList(); }
    @Override public void registerTeam(Long compId, Long teamId) { jpaRepo.registerTeam(compId, teamId); }
    @Override public boolean isTeamRegistered(Long compId, Long teamId) { return jpaRepo.existsByCompetitionIdAndTeamId(compId, teamId); }

    private Competition mapToDomain(CompetitionJpaEntity e) {
        return new Competition(e.getId(), e.getName(), e.getStartDate(), e.getEndDate(), e.getType());
    }
}