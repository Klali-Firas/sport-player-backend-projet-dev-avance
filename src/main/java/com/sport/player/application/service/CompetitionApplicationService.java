package com.sport.player.application.service;

import com.sport.player.application.dto.*;
import com.sport.player.domain.model.Competition;
import com.sport.player.domain.repository.CompetitionRepository;
import com.sport.player.domain.service.CompetitionRegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CompetitionApplicationService {

    private final CompetitionRepository competitionRepository;
    private final CompetitionRegistrationService registrationService;

    public CompetitionApplicationService(CompetitionRepository competitionRepository,
                                         CompetitionRegistrationService registrationService) {
        this.competitionRepository = competitionRepository;
        this.registrationService = registrationService;
    }

    @Transactional
    public CompetitionResponse createCompetition(CreateCompetitionRequest request) {
        Competition comp = new Competition(null, request.name(), request.startDate(), request.endDate(), request.type());
        Competition saved = competitionRepository.save(comp);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<CompetitionResponse> getAllCompetitions() {
        return competitionRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Transactional
    public void registerTeam(Long competitionId, RegisterTeamRequest request) {
        // Delegate to the Domain Service to enforce business rules
        registrationService.registerTeamToCompetition(competitionId, request.teamId());
    }

    private CompetitionResponse mapToResponse(Competition c) {
        return new CompetitionResponse(c.getId(), c.getName(), c.getStartDate(), c.getEndDate(), c.getType());
    }
}