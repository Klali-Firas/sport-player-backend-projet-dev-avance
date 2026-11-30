package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.SportCategory;
import com.sport.player.domain.repository.SportCategoryRepository;
import com.sport.player.infrastructure.persistence.entity.SportCategoryJpaEntity;
import com.sport.player.infrastructure.persistence.repository.SportCategoryJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class SportCategoryRepositoryAdapter implements SportCategoryRepository {
    private final SportCategoryJpaRepository jpaRepository;
    public SportCategoryRepositoryAdapter(SportCategoryJpaRepository jpaRepository) { this.jpaRepository = jpaRepository; }
    @Override public SportCategory save(SportCategory item) {
        SportCategoryJpaEntity entity = new SportCategoryJpaEntity();
        entity.setId(item.id());
        entity.setName(item.name());
        entity.setSubCategory(item.subCategory());
        return map(jpaRepository.save(entity));
    }
    @Override public Optional<SportCategory> findById(Long id) { return jpaRepository.findById(id).map(this::map); }
    @Override public List<SportCategory> findAll() { return jpaRepository.findAll().stream().map(this::map).toList(); }
    @Override public long count() { return jpaRepository.count(); }
    @Override public void deleteById(Long id) { jpaRepository.deleteById(id); }
    @Override public boolean existsByName(String value) { return jpaRepository.existsByName(value); }
    private SportCategory map(SportCategoryJpaEntity entity) { return new SportCategory(entity.getId(), entity.getName(), entity.getSubCategory()); }
}
