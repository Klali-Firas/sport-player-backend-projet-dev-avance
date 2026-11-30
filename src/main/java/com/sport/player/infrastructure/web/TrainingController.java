package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.CreateTrainingRequest;
import com.sport.player.application.dto.ScheduleTrainingRequest;
import com.sport.player.application.dto.TrainingResponse;
import com.sport.player.application.service.TrainingApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/v1/trainings", "/api/v1/training-sessions"})
@CrossOrigin(origins = "http://localhost:3000")
public class TrainingController {
    private final TrainingApplicationService service;

    public TrainingController(TrainingApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TrainingResponse> schedule(@RequestBody ScheduleTrainingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.scheduleSession(request));
    }

    @PostMapping("/create")
    public ResponseEntity<TrainingResponse> create(@RequestBody CreateTrainingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTraining(request));
    }

    @GetMapping("/player/{playerId}")
    public ResponseEntity<List<TrainingResponse>> getByPlayer(@PathVariable Long playerId) {
        return ResponseEntity.ok(service.getSessionsByPlayer(playerId));
    }

    @GetMapping
    public ResponseEntity<List<TrainingResponse>> getByPlayerQuery(@RequestParam(required = false) Long playerId) {
        if (playerId == null) {
            throw new IllegalArgumentException("playerId is required");
        }
        return ResponseEntity.ok(service.getSessionsByPlayer(playerId));
    }
}
