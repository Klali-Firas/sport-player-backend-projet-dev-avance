package com.sport.player.application.service;

import com.sport.player.application.dto.CreatePlayerRequest;
import com.sport.player.application.dto.PlayerResponse;
import com.sport.player.domain.model.Player;
import com.sport.player.domain.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlayerApplicationService {

    private final PlayerRepository playerRepository;

    // Constructor Injection (Best Practice)
    public PlayerApplicationService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Transactional
    public PlayerResponse createPlayer(CreatePlayerRequest request) {
        // 1. Map DTO to Domain
        Player player = new Player();
        player.setFirstName(request.firstName());
        player.setLastName(request.lastName());
        player.setDateOfBirth(request.dateOfBirth());
        player.setPosition(request.position());
        player.setTeamId(request.teamId());

        // 2. Execute Domain Logic (Save)
        Player savedPlayer = playerRepository.save(player);

        // 3. Map Domain back to DTO
        return mapToResponse(savedPlayer);
    }

    @Transactional(readOnly = true)
    public List<PlayerResponse> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    private PlayerResponse mapToResponse(Player player) {
        return new PlayerResponse(
                player.getId(),
                player.getFirstName(),
                player.getLastName(),
                player.getDateOfBirth(),
                player.getPosition(),
                player.getTeamId()
        );
    }
}