package com.sport.player.domain.service;
import com.sport.player.application.exception.BusinessRuleException;
import com.sport.player.domain.model.Intensity;
import com.sport.player.domain.model.TrainingSession;
import com.sport.player.domain.repository.TrainingRepository;

public class TrainingDomainService {
    private final TrainingRepository repository;
    public TrainingDomainService(TrainingRepository repository) { this.repository = repository; }

    public TrainingSession scheduleSession(TrainingSession session) {
        if (session == null) throw new BusinessRuleException("Training session is required.");
        if (session.getPlayerId() == null) throw new BusinessRuleException("Player is required.");
        if (session.getType() == null) throw new BusinessRuleException("Training type is required.");
        if (session.getIntensity() == null) throw new BusinessRuleException("Intensity is required.");
        if (session.getScheduledDate() == null) throw new BusinessRuleException("Scheduled date is required.");
        if (session.getDurationMinutes() <= 0) throw new BusinessRuleException("Duration must be positive.");

        if (session.getIntensity() == Intensity.HIGH) {
            long count = repository.countHighIntensityByPlayerAndWeek(session.getPlayerId(), session.getScheduledDate());
            if (count >= 3) throw new BusinessRuleException("Overtraining risk: Player already has 3 high-intensity sessions this week.");
        }
        return repository.save(session);
    }
}