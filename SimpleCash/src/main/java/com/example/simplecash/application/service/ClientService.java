package com.example.simplecash.application.service;

import com.example.simplecash.domain.exception.ClientNotFoundException;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.CompteCourant;
import com.example.simplecash.domain.model.CompteEpargne;
import com.example.simplecash.domain.port.in.AddCompteCourantUseCase;
import com.example.simplecash.domain.port.in.AddCompteEpargneUseCase;
import com.example.simplecash.domain.port.in.GetClientUseCase;
import com.example.simplecash.domain.port.out.ClientPersistencePort;
import com.example.simplecash.domain.port.out.CompteCourantPersistencePort;
import com.example.simplecash.domain.port.out.CompteEpargnePersistencePort;

import java.time.LocalDate;
import java.util.List;

public class ClientService implements GetClientUseCase, AddCompteCourantUseCase, AddCompteEpargneUseCase {

    private final ClientPersistencePort clientPersistencePort;
    private final CompteCourantPersistencePort compteCourantPersistencePort;
    private final CompteEpargnePersistencePort compteEpargnePersistencePort;

    public ClientService(ClientPersistencePort clientPersistencePort,
            CompteCourantPersistencePort compteCourantPersistencePort,
            CompteEpargnePersistencePort compteEpargnePersistencePort) {
        this.clientPersistencePort = clientPersistencePort;
        this.compteCourantPersistencePort = compteCourantPersistencePort;
        this.compteEpargnePersistencePort = compteEpargnePersistencePort;
    }

    @Override
    public Client getClientById(Long id) {
        return clientPersistencePort.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
    }

    @Override
    public List<Client> getAllClients() {
        return clientPersistencePort.findAll();
    }

    @Override
    public Client addCompteCourant(AddCompteCourantCommand command) {
        Client client = clientPersistencePort.findById(command.clientId())
                .orElseThrow(() -> new ClientNotFoundException(command.clientId()));

        CompteCourant compteCourant = CompteCourant.builder()
                .numeroCompte(command.numeroCompte())
                .solde(command.soldeInitial() != null ? command.soldeInitial() : 0.0)
                .dateOuverture(LocalDate.now())
                .decouvertAutorise(command.decouvertAutorise() != null ? command.decouvertAutorise() : 1000.0)
                .build();

        CompteCourant savedCompte = compteCourantPersistencePort.save(compteCourant);
        Client updatedClient = client.withCompteCourant(savedCompte);

        return clientPersistencePort.save(updatedClient);
    }

    @Override
    public Client addCompteEpargne(AddCompteEpargneCommand command) {
        Client client = clientPersistencePort.findById(command.clientId())
                .orElseThrow(() -> new ClientNotFoundException(command.clientId()));

        CompteEpargne compteEpargne = CompteEpargne.builder()
                .numeroCompte(command.numeroCompte())
                .solde(command.soldeInitial() != null ? command.soldeInitial() : 0.0)
                .dateOuverture(LocalDate.now())
                .tauxRemuneration(command.tauxRemuneration() != null ? command.tauxRemuneration() : 0.03)
                .build();

        CompteEpargne savedCompte = compteEpargnePersistencePort.save(compteEpargne);
        Client updatedClient = client.withCompteEpargne(savedCompte);

        return clientPersistencePort.save(updatedClient);
    }
}
