package com.sport.player.application.config;

import com.sport.player.domain.repository.CompetitionRepository;
import com.sport.player.domain.service.CompetitionRegistrationService;
import com.sport.player.domain.service.TrainingDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainServiceConfig {

    // This tells Spring: "When someone asks for CompetitionRegistrationService,
    // create it using the CompetitionRepository adapter."
    @Bean
    public CompetitionRegistrationService competitionRegistrationService(CompetitionRepository repository) {
        return new CompetitionRegistrationService(repository);
    }
    @Bean
    public TrainingDomainService trainingDomainService(com.sport.player.domain.repository.TrainingRepository trainingRepository) {
        return new TrainingDomainService(trainingRepository);
    }
}