package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.StaffRequest;
import com.sport.player.application.dto.StaffResponse;
import com.sport.player.application.service.StaffApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/staff")
public class StaffController {
    private final StaffApplicationService service;
    public StaffController(StaffApplicationService service) { this.service = service; }
    @GetMapping public List<StaffResponse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public StaffResponse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<StaffResponse> create(@Valid @RequestBody StaffRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @PutMapping("/{id}") public StaffResponse update(@PathVariable Long id, @Valid @RequestBody StaffRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
