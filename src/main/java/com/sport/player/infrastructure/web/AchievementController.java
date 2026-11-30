package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.AchievementRequest;
import com.sport.player.application.dto.AchievementResponse;
import com.sport.player.application.service.AchievementApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/achievements")
public class AchievementController {
    private final AchievementApplicationService service;
    public AchievementController(AchievementApplicationService service) { this.service = service; }
    @GetMapping public List<AchievementResponse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public AchievementResponse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<AchievementResponse> create(@Valid @RequestBody AchievementRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @PutMapping("/{id}") public AchievementResponse update(@PathVariable Long id, @Valid @RequestBody AchievementRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
