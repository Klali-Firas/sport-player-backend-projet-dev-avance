package com.sport.player.application.service;

import com.sport.player.application.dto.CreateTeamRequest;
import com.sport.player.application.dto.TeamResponse;
import com.sport.player.domain.model.Team;
import com.sport.player.domain.repository.TeamRepository;
import com.sport.player.domain.repository.SportCategoryRepository;
import com.sport.player.application.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeamApplicationService {

    private final TeamRepository teamRepository;
    private final SportCategoryRepository sportCategoryRepository;

    public TeamApplicationService(TeamRepository teamRepository, SportCategoryRepository sportCategoryRepository) {
        this.teamRepository = teamRepository;
        this.sportCategoryRepository = sportCategoryRepository;
    }

    @Transactional
    public TeamResponse createTeam(CreateTeamRequest request) {
        if (request.sportCategoryId() != null
                && sportCategoryRepository.findById(request.sportCategoryId()).isEmpty()) {
            throw new ResourceNotFoundException("Sport category not found: " + request.sportCategoryId());
        }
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