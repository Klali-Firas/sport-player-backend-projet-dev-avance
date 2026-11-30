package com.sport.player.application.service;

import com.sport.player.application.dto.CreateTeamRequest;
import com.sport.player.application.dto.TeamResponse;
import com.sport.player.domain.model.Team;
import com.sport.player.domain.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeamApplicationService {

    private final TeamRepository teamRepository;

    public TeamApplicationService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Transactional
    public TeamResponse createTeam(CreateTeamRequest request) {
        Team team = new Team();
        team.setName(request.name());
        team.setSportCategoryId(request.sportCategoryId());

        Team savedTeam = teamRepository.save(team);
        return mapToResponse(savedTeam);
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TeamResponse mapToResponse(Team team) {
        return new TeamResponse(team.getId(), team.getName(), team.getSportCategoryId());
    }
}