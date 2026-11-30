package com.sport.player.domain.repository;

import com.sport.player.domain.model.Player;
import java.util.List;
import java.util.Optional;

public interface PlayerRepository {
    Player save(Player player);
    Optional<Player> findById(Long id);
    List<Player> findAll();
    long count();
    void deleteById(Long id);
}