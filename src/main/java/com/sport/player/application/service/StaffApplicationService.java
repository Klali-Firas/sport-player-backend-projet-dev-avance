package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.application.exception.*;
import com.sport.player.domain.model.Staff;
import com.sport.player.domain.repository.StaffRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StaffApplicationService {
    private final StaffRepository repository;
    private final com.sport.player.domain.repository.TeamRepository teamRepository;
    public StaffApplicationService(StaffRepository repository, com.sport.player.domain.repository.TeamRepository teamRepository) { this.repository = repository; this.teamRepository = teamRepository; }
    @Transactional(readOnly = true) public List<StaffResponse> getAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly = true) public StaffResponse getById(Long id) { return response(find(id)); }
    @Transactional public StaffResponse create(StaffRequest request) { validate(request, null); return response(repository.save(new Staff(null, request.firstName(), request.lastName(), request.email(), request.phone(), request.role(), request.teamId()))); }
    @Transactional public StaffResponse update(Long id, StaffRequest request) { Staff current = find(id); validate(request, current); return response(repository.save(new Staff(id, request.firstName(), request.lastName(), request.email(), request.phone(), request.role(), request.teamId()))); }
    @Transactional public void delete(Long id) { Staff current = find(id);  repository.deleteById(id); }
    private Staff find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Staff not found: " + id)); }
    private void validate(StaffRequest request, Staff current) {
        if (repository.existsByEmail(request.email()) && (current == null || !request.email().equals(current.email()))) throw new BusinessRuleException("Staff email already exists");
        if (request.teamId() != null && teamRepository.findById(request.teamId()).isEmpty()) throw new ResourceNotFoundException("Team not found: " + request.teamId());
    }
    private StaffResponse response(Staff item) { return new StaffResponse(item.id(), item.firstName(), item.lastName(), item.email(), item.phone(), item.role(), item.teamId()); }
}
