package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.application.exception.*;
import com.sport.player.domain.model.Equipment;
import com.sport.player.domain.repository.EquipmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EquipmentApplicationService {
    private final EquipmentRepository repository;
    private final com.sport.player.domain.repository.FacilityRepository facilityRepository;
    public EquipmentApplicationService(EquipmentRepository repository, com.sport.player.domain.repository.FacilityRepository facilityRepository) { this.repository = repository; this.facilityRepository = facilityRepository; }
    @Transactional(readOnly = true) public List<EquipmentResponse> getAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly = true) public EquipmentResponse getById(Long id) { return response(find(id)); }
    @Transactional public EquipmentResponse create(EquipmentRequest request) { validate(request, null); return response(repository.save(new Equipment(null, request.name(), request.category(), request.quantity(), request.status(), request.location(), request.facilityId()))); }
    @Transactional public EquipmentResponse update(Long id, EquipmentRequest request) { Equipment current = find(id); validate(request, current); return response(repository.save(new Equipment(id, request.name(), request.category(), request.quantity(), request.status(), request.location(), request.facilityId()))); }
    @Transactional public void delete(Long id) { Equipment current = find(id);  repository.deleteById(id); }
    private Equipment find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Equipment not found: " + id)); }
    private void validate(EquipmentRequest request, Equipment current) {
        if (request.facilityId() != null && facilityRepository.findById(request.facilityId()).isEmpty()) throw new ResourceNotFoundException("Facility not found: " + request.facilityId());
    }
    private EquipmentResponse response(Equipment item) { return new EquipmentResponse(item.id(), item.name(), item.category(), item.quantity(), item.status(), item.location(), item.facilityId()); }
}
