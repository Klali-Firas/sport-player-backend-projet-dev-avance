package com.sport.player.application.service;

import com.sport.player.application.dto.CreateTrainingRequest;
import com.sport.player.application.dto.ScheduleTrainingRequest;
import com.sport.player.application.dto.TrainingResponse;
import com.sport.player.domain.model.TrainingSession;
import com.sport.player.domain.repository.TrainingRepository;
import com.sport.player.domain.service.TrainingDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TrainingApplicationService {
    private final TrainingRepository trainingRepository;
    private final TrainingDomainService trainingDomainService;

    public TrainingApplicationService(TrainingRepository trainingRepository,
                                      TrainingDomainService trainingDomainService) {
        this.trainingRepository = trainingRepository;
        this.trainingDomainService = trainingDomainService;
    }

    @Transactional
    public TrainingResponse scheduleSession(ScheduleTrainingRequest request) {
        TrainingSession session = new TrainingSession(
                null,
                request.playerId(),
                request.type(),
                request.intensity(),
                request.durationMinutes(),
                request.scheduledDate(),
                request.notes());
        return mapToResponse(trainingDomainService.scheduleSession(session));
    }

    @Transactional
    public TrainingResponse scheduleSession(CreateTrainingRequest request) {
        return scheduleSession(new ScheduleTrainingRequest(
                request.playerId(),
                request.type(),
                request.intensity(),
                request.durationMinutes(),
                request.scheduledDate(),
                request.notes()));
    }

    @Transactional
    public TrainingResponse createTraining(CreateTrainingRequest request) {
        return scheduleSession(request);
    }

    @Transactional(readOnly = true)
    public List<TrainingResponse> getSessionsByPlayer(Long playerId) {
        return trainingRepository.findByPlayerId(playerId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TrainingResponse> getAllForPlayer(Long playerId) {
        return getSessionsByPlayer(playerId);
    }

    private TrainingResponse mapToResponse(TrainingSession session) {
        return new TrainingResponse(
                session.getId(),
                session.getPlayerId(),
                session.getType(),
                session.getIntensity(),
                session.getDurationMinutes(),
                session.getScheduledDate(),
                session.getNotes());
    }
}
