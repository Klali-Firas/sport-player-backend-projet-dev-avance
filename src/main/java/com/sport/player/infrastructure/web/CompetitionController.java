package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.*;
import com.sport.player.application.service.CompetitionApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/competitions")
@CrossOrigin(origins = "http://localhost:3000")
public class CompetitionController {
    private final CompetitionApplicationService service;

    public CompetitionController(CompetitionApplicationService service) { this.service = service; }

    @PostMapping public ResponseEntity<CompetitionResponse> create(@RequestBody CreateCompetitionRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCompetition(req));
    }

    @GetMapping public ResponseEntity<List<CompetitionResponse>> getAll() {
        return ResponseEntity.ok(service.getAllCompetitions());
    }

    @PostMapping("/{id}/register") public ResponseEntity<Void> registerTeam(@PathVariable Long id, @RequestBody RegisterTeamRequest req) {
        service.registerTeam(id, req);
        return ResponseEntity.ok().build();
    }
}