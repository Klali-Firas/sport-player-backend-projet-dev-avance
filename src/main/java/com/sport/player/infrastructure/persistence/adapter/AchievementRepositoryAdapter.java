package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Achievement;
import com.sport.player.domain.repository.AchievementRepository;
import com.sport.player.infrastructure.persistence.entity.AchievementJpaEntity;
import com.sport.player.infrastructure.persistence.repository.AchievementJpaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class AchievementRepositoryAdapter implements AchievementRepository {
    private final AchievementJpaRepository jpaRepository;
    public AchievementRepositoryAdapter(AchievementJpaRepository jpaRepository) { this.jpaRepository = jpaRepository; }
    @Override public Achievement save(Achievement item) {
        AchievementJpaEntity entity = new AchievementJpaEntity();
        entity.setId(item.id());
        entity.setTitle(item.title());
        entity.setDescription(item.description());
        entity.setLevel(item.level());
        entity.setAwardedAt(item.awardedAt());
        entity.setRecipientType(item.recipientType());
        entity.setRecipientId(item.recipientId());
        return map(jpaRepository.save(entity));
    }
    @Override public Optional<Achievement> findById(Long id) { return jpaRepository.findById(id).map(this::map); }
    @Override public List<Achievement> findAll() { return jpaRepository.findAll().stream().map(this::map).toList(); }
    @Override public long count() { return jpaRepository.count(); }
    @Override public void deleteById(Long id) { jpaRepository.deleteById(id); }
    private Achievement map(AchievementJpaEntity entity) { return new Achievement(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getLevel(), entity.getAwardedAt(), entity.getRecipientType(), entity.getRecipientId()); }
}
