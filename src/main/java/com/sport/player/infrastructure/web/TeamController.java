package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.CreateTeamRequest;
import com.sport.player.application.dto.TeamResponse;
import com.sport.player.application.service.TeamApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teams")
@CrossOrigin(origins = "http://localhost:3000")
public class TeamController {

    private final TeamApplicationService teamService;

    public TeamController(TeamApplicationService teamService) {
        this.teamService = teamService;
    }

    @PostMapping
    public ResponseEntity<TeamResponse> createTeam(@Valid @RequestBody CreateTeamRequest request) {
        TeamResponse response = teamService.createTeam(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TeamResponse>> getAllTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }
}