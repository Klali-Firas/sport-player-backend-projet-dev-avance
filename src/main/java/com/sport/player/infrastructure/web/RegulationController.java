package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.RegulationRequest;
import com.sport.player.application.dto.RegulationResponse;
import com.sport.player.application.service.RegulationApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/regulations")
public class RegulationController {
    private final RegulationApplicationService service;
    public RegulationController(RegulationApplicationService service) { this.service = service; }
    @GetMapping public List<RegulationResponse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public RegulationResponse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<RegulationResponse> create(@Valid @RequestBody RegulationRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @PutMapping("/{id}") public RegulationResponse update(@PathVariable Long id, @Valid @RequestBody RegulationRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
