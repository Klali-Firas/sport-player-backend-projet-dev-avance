package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.application.exception.*;
import com.sport.player.domain.model.Achievement;
import com.sport.player.domain.repository.AchievementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.sport.player.domain.model.RecipientType;
import com.sport.player.domain.repository.PlayerRepository;
import com.sport.player.domain.repository.TeamRepository;

@Service
public class AchievementApplicationService {
    private final AchievementRepository repository;
    private final com.sport.player.domain.repository.PlayerRepository playerRepository;
    private final com.sport.player.domain.repository.TeamRepository teamRepository;
    private final com.sport.player.domain.repository.StaffRepository staffRepository;
    public AchievementApplicationService(AchievementRepository repository, com.sport.player.domain.repository.PlayerRepository playerRepository, com.sport.player.domain.repository.TeamRepository teamRepository, com.sport.player.domain.repository.StaffRepository staffRepository) { this.repository = repository; this.playerRepository = playerRepository; this.teamRepository = teamRepository; this.staffRepository = staffRepository; }
    @Transactional(readOnly = true) public List<AchievementResponse> getAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly = true) public AchievementResponse getById(Long id) { return response(find(id)); }
    @Transactional public AchievementResponse create(AchievementRequest request) { validate(request, null); return response(repository.save(new Achievement(null, request.title(), request.description(), request.level(), request.awardedAt(), request.recipientType(), request.recipientId()))); }
    @Transactional public AchievementResponse update(Long id, AchievementRequest request) { Achievement current = find(id); validate(request, current); return response(repository.save(new Achievement(id, request.title(), request.description(), request.level(), request.awardedAt(), request.recipientType(), request.recipientId()))); }
    @Transactional public void delete(Long id) { Achievement current = find(id);  repository.deleteById(id); }
    private Achievement find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Achievement not found: " + id)); }
    private void validate(AchievementRequest request, Achievement current) {
        boolean recipientExists = switch (request.recipientType()) { case PLAYER -> playerRepository.findById(request.recipientId()).isPresent(); case TEAM -> teamRepository.findById(request.recipientId()).isPresent(); case STAFF -> staffRepository.findById(request.recipientId()).isPresent(); };
        if (!recipientExists) throw new ResourceNotFoundException("Achievement recipient not found");
    }
    private AchievementResponse response(Achievement item) { return new AchievementResponse(item.id(), item.title(), item.description(), item.level(), item.awardedAt(), item.recipientType(), item.recipientId()); }
}
