package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.application.exception.*;
import com.sport.player.domain.model.SportCategory;
import com.sport.player.domain.repository.SportCategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class SportCategoryApplicationService {
    private final SportCategoryRepository repository;
    private final com.sport.player.domain.repository.TeamRepository teamRepository;
    public SportCategoryApplicationService(SportCategoryRepository repository, com.sport.player.domain.repository.TeamRepository teamRepository) { this.repository = repository; this.teamRepository = teamRepository; }
    @Transactional(readOnly = true) public List<SportCategoryResponse> getAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly = true) public SportCategoryResponse getById(Long id) { return response(find(id)); }
    @Transactional public SportCategoryResponse create(SportCategoryRequest request) { validate(request, null); return response(repository.save(new SportCategory(null, request.name(), request.subCategory()))); }
    @Transactional public SportCategoryResponse update(Long id, SportCategoryRequest request) { SportCategory current = find(id); validate(request, current); return response(repository.save(new SportCategory(id, request.name(), request.subCategory()))); }
    @Transactional public void delete(Long id) { find(id); if (teamRepository.existsBySportCategoryId(id)) throw new BusinessRuleException("Cannot delete sport category while teams reference it"); repository.deleteById(id); }
    private SportCategory find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("SportCategory not found: " + id)); }
    private void validate(SportCategoryRequest request, SportCategory current) {
        if (repository.existsByName(request.name()) && (current == null || !request.name().equals(current.name()))) throw new BusinessRuleException("SportCategory name already exists");
    }
    private SportCategoryResponse response(SportCategory item) { return new SportCategoryResponse(item.id(), item.name(), item.subCategory()); }
}
