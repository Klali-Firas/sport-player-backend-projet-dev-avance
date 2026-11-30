package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.application.exception.*;
import com.sport.player.domain.model.Regulation;
import com.sport.player.domain.repository.RegulationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RegulationApplicationService {
    private final RegulationRepository repository;
    public RegulationApplicationService(RegulationRepository repository) { this.repository = repository; }
    @Transactional(readOnly = true) public List<RegulationResponse> getAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly = true) public RegulationResponse getById(Long id) { return response(find(id)); }
    @Transactional public RegulationResponse create(RegulationRequest request) { return response(repository.save(new Regulation(null, request.title(), request.summary(), request.category(), request.jurisdiction(), request.effectiveDate(), request.reviewDate(), request.documentUrl(), request.status()))); }
    @Transactional public RegulationResponse update(Long id, RegulationRequest request) { find(id); return response(repository.save(new Regulation(id, request.title(), request.summary(), request.category(), request.jurisdiction(), request.effectiveDate(), request.reviewDate(), request.documentUrl(), request.status()))); }
    @Transactional public void delete(Long id) { Regulation current = find(id);  repository.deleteById(id); }
    private Regulation find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Regulation not found: " + id)); }
    private RegulationResponse response(Regulation item) { return new RegulationResponse(item.id(), item.title(), item.summary(), item.category(), item.jurisdiction(), item.effectiveDate(), item.reviewDate(), item.documentUrl(), item.status()); }
}
