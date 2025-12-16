package com.example.simplecash.config;

import com.example.simplecash.application.service.*;
import com.example.simplecash.domain.port.out.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Bean Configuration for Hexagonal Architecture
 *
 * This configuration class wires the application layer services with their
 * dependencies.
 * It demonstrates the Dependency Inversion Principle:
 * - Services depend on port interfaces (abstractions)
 * - Port implementations (adapters) are injected by Spring
 * - The domain layer remains framework-free
 */
@Configuration
public class BeanConfiguration {

    @Bean
    public ClientService clientService(ClientPersistencePort clientPersistencePort,
            CompteCourantPersistencePort compteCourantPersistencePort,
            CompteEpargnePersistencePort compteEpargnePersistencePort) {
        return new ClientService(clientPersistencePort, compteCourantPersistencePort, compteEpargnePersistencePort);
    }

    @Bean
    public ConseillerService conseillerService(ConseillerPersistencePort conseillerPersistencePort,
            ClientPersistencePort clientPersistencePort,
            ManagerPersistencePort managerPersistencePort,
            CompteCourantPersistencePort compteCourantPersistencePort) {
        return new ConseillerService(conseillerPersistencePort, clientPersistencePort,
                managerPersistencePort, compteCourantPersistencePort);
    }

    @Bean
    public ManagerService managerService(ManagerPersistencePort managerPersistencePort,
            ConseillerPersistencePort conseillerPersistencePort,
            ClientPersistencePort clientPersistencePort) {
        return new ManagerService(managerPersistencePort, conseillerPersistencePort, clientPersistencePort);
    }

    @Bean
    public AgenceService agenceService(AgencePersistencePort agencePersistencePort,
            ManagerPersistencePort managerPersistencePort) {
        return new AgenceService(agencePersistencePort, managerPersistencePort);
    }

    @Bean
    public CardService cardService(CardPersistencePort cardPersistencePort,
            ClientPersistencePort clientPersistencePort) {
        return new CardService(cardPersistencePort, clientPersistencePort);
    }
}
