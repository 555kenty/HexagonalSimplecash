package com.example.simplecash.application.service;

import com.example.simplecash.domain.exception.AgenceNotFoundException;
import com.example.simplecash.domain.exception.ManagerNotFoundException;
import com.example.simplecash.domain.model.Agence;
import com.example.simplecash.domain.model.Manager;
import com.example.simplecash.domain.port.in.*;
import com.example.simplecash.domain.port.out.AgencePersistencePort;
import com.example.simplecash.domain.port.out.ManagerPersistencePort;

import java.util.List;

public class AgenceService implements
        GetAgenceUseCase,
        CreateAgenceUseCase,
        UpdateAgenceUseCase,
        DeleteAgenceUseCase {

    private final AgencePersistencePort agencePersistencePort;
    private final ManagerPersistencePort managerPersistencePort;

    public AgenceService(AgencePersistencePort agencePersistencePort,
            ManagerPersistencePort managerPersistencePort) {
        this.agencePersistencePort = agencePersistencePort;
        this.managerPersistencePort = managerPersistencePort;
    }

    @Override
    public Agence getAgenceById(String id) {
        return agencePersistencePort.findById(id)
                .orElseThrow(() -> new AgenceNotFoundException(id));
    }

    @Override
    public List<Agence> getAllAgences() {
        return agencePersistencePort.findAll();
    }

    @Override
    public Agence createAgence(CreateAgenceCommand command) {
        if (command.managerId() != null) {
            managerPersistencePort.findById(command.managerId())
                    .orElseThrow(() -> new ManagerNotFoundException(command.managerId()));
        }

        Agence agence = Agence.builder()
                .id(command.id())
                .dateCreation(command.dateCreation())
                .managerId(command.managerId())
                .build();

        agence.validate();
        return agencePersistencePort.save(agence);
    }

    @Override
    public Agence updateAgence(UpdateAgenceCommand command) {
        Agence existing = agencePersistencePort.findById(command.id())
                .orElseThrow(() -> new AgenceNotFoundException(command.id()));

        if (command.managerId() != null) {
            managerPersistencePort.findById(command.managerId())
                    .orElseThrow(() -> new ManagerNotFoundException(command.managerId()));
        }

        Agence updated = Agence.builder()
                .id(existing.getId())
                .dateCreation(command.dateCreation() != null ? command.dateCreation() : existing.getDateCreation())
                .managerId(command.managerId() != null ? command.managerId() : existing.getManagerId())
                .build();

        return agencePersistencePort.save(updated);
    }

    @Override
    public void deleteAgence(String id) {
        Agence agence = agencePersistencePort.findById(id).orElse(null);
        if (agence != null) {
            if (agence.getManagerId() != null) {
                Manager manager = managerPersistencePort.findById(agence.getManagerId()).orElse(null);
                if (manager != null) {
                    Manager updatedManager = manager.withAgenceId(null);
                    managerPersistencePort.save(updatedManager);
                }
            }
            agencePersistencePort.deleteById(id);
        }
    }
}
