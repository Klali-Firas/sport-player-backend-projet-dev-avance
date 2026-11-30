package com.sport.player.application.service;

import com.sport.player.application.dto.DashboardOverviewResponse;
import com.sport.player.application.dto.TeamRosterResponse;
import com.sport.player.domain.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardQueryService {
    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    private final StaffRepository staffRepository;
    private final EquipmentRepository equipmentRepository;
    private final FacilityRepository facilityRepository;
    private final AchievementRepository achievementRepository;
    private final RegulationRepository regulationRepository;

    public DashboardQueryService(
            PlayerRepository playerRepository,
            TeamRepository teamRepository,
            StaffRepository staffRepository,
            EquipmentRepository equipmentRepository,
            FacilityRepository facilityRepository,
            AchievementRepository achievementRepository,
            RegulationRepository regulationRepository
    ) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
        this.staffRepository = staffRepository;
        this.equipmentRepository = equipmentRepository;
        this.facilityRepository = facilityRepository;
        this.achievementRepository = achievementRepository;
        this.regulationRepository = regulationRepository;
    }

    @Transactional(readOnly = true)
    public DashboardOverviewResponse overview() {
        return new DashboardOverviewResponse(
                playerRepository.count(),
                teamRepository.count(),
                staffRepository.count(),
                equipmentRepository.count(),
                facilityRepository.count(),
                achievementRepository.count(),
                regulationRepository.count()
        );
    }

    @Transactional(readOnly = true)
    public List<TeamRosterResponse> teamRoster() {
        Map<Long, Long> counts = playerRepository.findAll().stream()
                .filter(player -> player.getTeamId() != null)
                .collect(Collectors.groupingBy(player -> player.getTeamId(), Collectors.counting()));
        return teamRepository.findAll().stream()
                .map(team -> new TeamRosterResponse(team.getId(), team.getName(), counts.getOrDefault(team.getId(), 0L)))
                .toList();
    }
}
