package com.sport.player.infrastructure.persistence.adapter;

import com.sport.player.domain.model.Player;
import com.sport.player.domain.model.Position;
import com.sport.player.domain.repository.PlayerRepository;
import com.sport.player.infrastructure.persistence.entity.PlayerJpaEntity;
import com.sport.player.infrastructure.persistence.repository.PlayerJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PlayerRepositoryAdapter implements PlayerRepository {

    private final PlayerJpaRepository jpaRepository;

    public PlayerRepositoryAdapter(PlayerJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Player save(Player player) {
        PlayerJpaEntity entity = mapToEntity(player);
        PlayerJpaEntity savedEntity = jpaRepository.save(entity);
        return mapToDomain(savedEntity);
    }

    @Override
    public Optional<Player> findById(Long id) {
        return jpaRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Player> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::mapToDomain)
                .toList();
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    // --- Mapping Methods ---
    private PlayerJpaEntity mapToEntity(Player player) {
        PlayerJpaEntity entity = new PlayerJpaEntity();
        entity.setId(player.getId());
        entity.setFirstName(player.getFirstName());
        entity.setLastName(player.getLastName());
        entity.setDateOfBirth(player.getDateOfBirth());
        entity.setPosition(player.getPosition()); // <-- SIMPLIFIED
        entity.setTeamId(player.getTeamId());
        return entity;
    }

    private Player mapToDomain(PlayerJpaEntity entity) {
        Player player = new Player();
        player.setId(entity.getId());
        player.setFirstName(entity.getFirstName());
        player.setLastName(entity.getLastName());
        player.setDateOfBirth(entity.getDateOfBirth());
        player.setPosition(entity.getPosition()); // <-- SIMPLIFIED
        player.setTeamId(entity.getTeamId());
        return player;
    }
}