package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.SportCategoryRequest;
import com.sport.player.application.dto.SportCategoryResponse;
import com.sport.player.application.service.SportCategoryApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/sport-categories")
public class SportCategoryController {
    private final SportCategoryApplicationService service;
    public SportCategoryController(SportCategoryApplicationService service) { this.service = service; }
    @GetMapping public List<SportCategoryResponse> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public SportCategoryResponse getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<SportCategoryResponse> create(@Valid @RequestBody SportCategoryRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
    @PutMapping("/{id}") public SportCategoryResponse update(@PathVariable Long id, @Valid @RequestBody SportCategoryRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
