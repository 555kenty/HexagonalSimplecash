package com.example.simplecash.application.service;

import com.example.simplecash.domain.exception.ClientNotFoundException;
import com.example.simplecash.domain.exception.ManagerNotFoundException;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.model.Manager;
import com.example.simplecash.domain.model.TypeClient;
import com.example.simplecash.domain.port.in.*;
import com.example.simplecash.domain.port.out.ClientPersistencePort;
import com.example.simplecash.domain.port.out.ConseillerPersistencePort;
import com.example.simplecash.domain.port.out.ManagerPersistencePort;

import java.util.ArrayList;
import java.util.List;

public class ManagerService implements
        GetManagerUseCase,
        CreateManagerUseCase,
        UpdateManagerUseCase,
        DeleteManagerUseCase,
        AddConseillerToManagerUseCase,
        AuditerComptesUseCase {

    private final ManagerPersistencePort managerPersistencePort;
    private final ConseillerPersistencePort conseillerPersistencePort;
    private final ClientPersistencePort clientPersistencePort;

    public ManagerService(ManagerPersistencePort managerPersistencePort,
            ConseillerPersistencePort conseillerPersistencePort,
            ClientPersistencePort clientPersistencePort) {
        this.managerPersistencePort = managerPersistencePort;
        this.conseillerPersistencePort = conseillerPersistencePort;
        this.clientPersistencePort = clientPersistencePort;
    }

    @Override
    public Manager getManagerById(Long id) {
        return managerPersistencePort.findById(id)
                .orElseThrow(() -> new ManagerNotFoundException(id));
    }

    @Override
    public List<Manager> getAllManagers() {
        return managerPersistencePort.findAll();
    }

    @Override
    public Manager createManager(CreateManagerCommand command) {
        Manager manager = Manager.builder()
                .nom(command.nom())
                .prenom(command.prenom())
                .email(command.email())
                .telephone(command.telephone())
                .build();

        manager.validate();
        return managerPersistencePort.save(manager);
    }

    @Override
    public Manager updateManager(UpdateManagerCommand command) {
        Manager existing = managerPersistencePort.findById(command.id())
                .orElseThrow(() -> new ManagerNotFoundException(command.id()));

        Manager updated = Manager.builder()
                .id(existing.getId())
                .nom(command.nom() != null ? command.nom() : existing.getNom())
                .prenom(command.prenom() != null ? command.prenom() : existing.getPrenom())
                .email(command.email() != null ? command.email() : existing.getEmail())
                .telephone(command.telephone() != null ? command.telephone() : existing.getTelephone())
                .agenceId(existing.getAgenceId())
                .conseillerIds(existing.getConseillerIds())
                .build();

        return managerPersistencePort.save(updated);
    }

    @Override
    public void deleteManager(Long id) {
        managerPersistencePort.deleteById(id);
    }

    @Override
    public Conseiller addConseillerToManager(AddConseillerToManagerCommand command) {
        Manager manager = managerPersistencePort.findById(command.managerId())
                .orElseThrow(() -> new ManagerNotFoundException(command.managerId()));

        Conseiller conseiller = Conseiller.builder()
                .nom(command.nom())
                .prenom(command.prenom())
                .email(command.email())
                .telephone(command.telephone())
                .managerId(command.managerId())
                .build();

        conseiller.validate();
        return conseillerPersistencePort.save(conseiller);
    }

    @Override
    public List<String> auditerComptes() {
        List<String> anomalies = new ArrayList<>();
        List<Client> clients = clientPersistencePort.findAll();

        for (Client client : clients) {
            if (client.getCompteCourant() != null) {
                double solde = client.getCompteCourant().getSolde() != null
                        ? client.getCompteCourant().getSolde()
                        : 0.0;

                if (client.getTypeClient() == TypeClient.PARTICULIER && solde < -5000) {
                    anomalies.add("ALERTE [Particulier] - Client ID " + client.getId()
                            + " (" + client.getNom() + ") : Solde " + solde + " < -5000");
                }

                if (client.getTypeClient() == TypeClient.ENTREPRISES && solde < -50000) {
                    anomalies.add("ALERTE [Entreprise] - Client ID " + client.getId()
                            + " (" + client.getNom() + ") : Solde " + solde + " < -50000");
                }
            }
        }

        if (anomalies.isEmpty()) {
            anomalies.add("Audit terminé : Aucune anomalie détectée.");
        }
        return anomalies;
    }
}
