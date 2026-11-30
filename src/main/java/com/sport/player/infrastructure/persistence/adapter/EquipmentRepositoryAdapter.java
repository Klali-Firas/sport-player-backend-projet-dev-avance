package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Equipment;
import com.sport.player.domain.repository.EquipmentRepository;
import com.sport.player.infrastructure.persistence.entity.EquipmentJpaEntity;
import com.sport.player.infrastructure.persistence.repository.EquipmentJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class EquipmentRepositoryAdapter implements EquipmentRepository {
    private final EquipmentJpaRepository jpaRepository;
    public EquipmentRepositoryAdapter(EquipmentJpaRepository jpaRepository) { this.jpaRepository = jpaRepository; }
    @Override public Equipment save(Equipment item) {
        EquipmentJpaEntity entity = new EquipmentJpaEntity();
        entity.setId(item.id());
        entity.setName(item.name());
        entity.setCategory(item.category());
        entity.setQuantity(item.quantity());
        entity.setStatus(item.status());
        entity.setLocation(item.location());
        entity.setFacilityId(item.facilityId());
        return map(jpaRepository.save(entity));
    }
    @Override public Optional<Equipment> findById(Long id) { return jpaRepository.findById(id).map(this::map); }
    @Override public List<Equipment> findAll() { return jpaRepository.findAll().stream().map(this::map).toList(); }
    @Override public long count() { return jpaRepository.count(); }
    @Override public void deleteById(Long id) { jpaRepository.deleteById(id); }
    @Override public boolean existsByFacilityId(Long facilityId) { return jpaRepository.existsByFacilityId(facilityId); }
    private Equipment map(EquipmentJpaEntity entity) { return new Equipment(entity.getId(), entity.getName(), entity.getCategory(), entity.getQuantity(), entity.getStatus(), entity.getLocation(), entity.getFacilityId()); }
}
