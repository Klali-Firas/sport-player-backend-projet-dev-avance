package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.CreatePlayerRequest;
import com.sport.player.application.dto.PlayerResponse;
import com.sport.player.application.service.PlayerApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/players")
@CrossOrigin(origins = "http://localhost:3000") // Allow Next.js to call this
public class PlayerController {

    private final PlayerApplicationService playerService;

    public PlayerController(PlayerApplicationService playerService) {
        this.playerService = playerService;
    }

    @PostMapping
    public ResponseEntity<PlayerResponse> createPlayer(@RequestBody CreatePlayerRequest request) {
        PlayerResponse response = playerService.createPlayer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PlayerResponse>> getAllPlayers() {
        List<PlayerResponse> players = playerService.getAllPlayers();
        return ResponseEntity.ok(players);
    }
}