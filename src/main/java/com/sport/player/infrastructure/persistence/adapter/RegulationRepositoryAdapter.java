package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Regulation;
import com.sport.player.domain.repository.RegulationRepository;
import com.sport.player.infrastructure.persistence.entity.RegulationJpaEntity;
import com.sport.player.infrastructure.persistence.repository.RegulationJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class RegulationRepositoryAdapter implements RegulationRepository {
    private final RegulationJpaRepository jpaRepository;
    public RegulationRepositoryAdapter(RegulationJpaRepository jpaRepository) { this.jpaRepository = jpaRepository; }
    @Override public Regulation save(Regulation item) {
        RegulationJpaEntity entity = new RegulationJpaEntity();
        entity.setId(item.id());
        entity.setTitle(item.title());
        entity.setSummary(item.summary());
        entity.setCategory(item.category());
        entity.setJurisdiction(item.jurisdiction());
        entity.setEffectiveDate(item.effectiveDate());
        entity.setReviewDate(item.reviewDate());
        entity.setDocumentUrl(item.documentUrl());
        entity.setStatus(item.status());
        return map(jpaRepository.save(entity));
    }
    @Override public Optional<Regulation> findById(Long id) { return jpaRepository.findById(id).map(this::map); }
    @Override public List<Regulation> findAll() { return jpaRepository.findAll().stream().map(this::map).toList(); }
    @Override public long count() { return jpaRepository.count(); }
    @Override public void deleteById(Long id) { jpaRepository.deleteById(id); }
    private Regulation map(RegulationJpaEntity entity) { return new Regulation(entity.getId(), entity.getTitle(), entity.getSummary(), entity.getCategory(), entity.getJurisdiction(), entity.getEffectiveDate(), entity.getReviewDate(), entity.getDocumentUrl(), entity.getStatus()); }
}
