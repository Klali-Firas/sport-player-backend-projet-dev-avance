package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Facility;
import com.sport.player.domain.repository.FacilityRepository;
import com.sport.player.infrastructure.persistence.entity.FacilityJpaEntity;
import com.sport.player.infrastructure.persistence.repository.FacilityJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class FacilityRepositoryAdapter implements FacilityRepository {
    private final FacilityJpaRepository jpaRepository;
    public FacilityRepositoryAdapter(FacilityJpaRepository jpaRepository) { this.jpaRepository = jpaRepository; }
    @Override public Facility save(Facility item) {
        FacilityJpaEntity entity = new FacilityJpaEntity();
        entity.setId(item.id());
        entity.setName(item.name());
        entity.setType(item.type());
        entity.setAddress(item.address());
        entity.setStatus(item.status());
        entity.setCapacity(item.capacity());
        return map(jpaRepository.save(entity));
    }
    @Override public Optional<Facility> findById(Long id) { return jpaRepository.findById(id).map(this::map); }
    @Override public List<Facility> findAll() { return jpaRepository.findAll().stream().map(this::map).toList(); }
    @Override public long count() { return jpaRepository.count(); }
    @Override public void deleteById(Long id) { jpaRepository.deleteById(id); }
    private Facility map(FacilityJpaEntity entity) { return new Facility(entity.getId(), entity.getName(), entity.getType(), entity.getAddress(), entity.getStatus(), entity.getCapacity()); }
}
