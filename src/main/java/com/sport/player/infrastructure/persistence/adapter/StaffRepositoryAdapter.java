package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Staff;
import com.sport.player.domain.repository.StaffRepository;
import com.sport.player.infrastructure.persistence.entity.StaffJpaEntity;
import com.sport.player.infrastructure.persistence.repository.StaffJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class StaffRepositoryAdapter implements StaffRepository {
    private final StaffJpaRepository jpaRepository;
    public StaffRepositoryAdapter(StaffJpaRepository jpaRepository) { this.jpaRepository = jpaRepository; }
    @Override public Staff save(Staff item) {
        StaffJpaEntity entity = new StaffJpaEntity();
        entity.setId(item.id());
        entity.setFirstName(item.firstName());
        entity.setLastName(item.lastName());
        entity.setEmail(item.email());
        entity.setPhone(item.phone());
        entity.setRole(item.role());
        entity.setTeamId(item.teamId());
        return map(jpaRepository.save(entity));
    }
    @Override public Optional<Staff> findById(Long id) { return jpaRepository.findById(id).map(this::map); }
    @Override public List<Staff> findAll() { return jpaRepository.findAll().stream().map(this::map).toList(); }
    @Override public long count() { return jpaRepository.count(); }
    @Override public void deleteById(Long id) { jpaRepository.deleteById(id); }
    @Override public boolean existsByEmail(String value) { return jpaRepository.existsByEmail(value); }
    private Staff map(StaffJpaEntity entity) { return new Staff(entity.getId(), entity.getFirstName(), entity.getLastName(), entity.getEmail(), entity.getPhone(), entity.getRole(), entity.getTeamId()); }
}
