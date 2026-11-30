package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.EquipmentRequest;
import com.sport.player.application.dto.EquipmentResponse;
import com.sport.player.application.service.EquipmentApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/equipment")
public class EquipmentController {
    private final EquipmentApplicationService service;
    public EquipmentController(EquipmentApplicationService service) { this.service = service; }
    @GetMapping public List<EquipmentResponse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public EquipmentResponse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<EquipmentResponse> create(@Valid @RequestBody EquipmentRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @PutMapping("/{id}") public EquipmentResponse update(@PathVariable Long id, @Valid @RequestBody EquipmentRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
