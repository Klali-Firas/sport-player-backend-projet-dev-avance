package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.application.exception.*;
import com.sport.player.domain.model.Facility;
import com.sport.player.domain.repository.FacilityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class FacilityApplicationService {
    private final FacilityRepository repository;
    private final com.sport.player.domain.repository.EquipmentRepository equipmentRepository;
    public FacilityApplicationService(FacilityRepository repository, com.sport.player.domain.repository.EquipmentRepository equipmentRepository) { this.repository = repository; this.equipmentRepository = equipmentRepository; }
    @Transactional(readOnly = true) public List<FacilityResponse> getAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly = true) public FacilityResponse getById(Long id) { return response(find(id)); }
    @Transactional public FacilityResponse create(FacilityRequest request) { return response(repository.save(new Facility(null, request.name(), request.type(), request.address(), request.status(), request.capacity()))); }
    @Transactional public FacilityResponse update(Long id, FacilityRequest request) { find(id); return response(repository.save(new Facility(id, request.name(), request.type(), request.address(), request.status(), request.capacity()))); }
    @Transactional public void delete(Long id) { find(id); if (equipmentRepository.existsByFacilityId(id)) throw new BusinessRuleException("Cannot delete facility while equipment references it"); repository.deleteById(id); }
    private Facility find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Facility not found: " + id)); }
    private FacilityResponse response(Facility item) { return new FacilityResponse(item.id(), item.name(), item.type(), item.address(), item.status(), item.capacity()); }
}
