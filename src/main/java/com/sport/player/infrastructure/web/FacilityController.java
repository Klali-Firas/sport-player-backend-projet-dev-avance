package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.FacilityRequest;
import com.sport.player.application.dto.FacilityResponse;
import com.sport.player.application.service.FacilityApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/facilities")
public class FacilityController {
    private final FacilityApplicationService service;
    public FacilityController(FacilityApplicationService service) { this.service = service; }
    @GetMapping public List<FacilityResponse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public FacilityResponse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<FacilityResponse> create(@Valid @RequestBody FacilityRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @PutMapping("/{id}") public FacilityResponse update(@PathVariable Long id, @Valid @RequestBody FacilityRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
