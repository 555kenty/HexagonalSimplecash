package com.example.simplecash.application.service;

import com.example.simplecash.domain.exception.ClientNotFoundException;
import com.example.simplecash.domain.exception.ConseillerNotFoundException;
import com.example.simplecash.domain.exception.InsufficientFundsException;
import com.example.simplecash.domain.exception.MaxClientsReachedException;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.CompteCourant;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.model.TypeClient;
import com.example.simplecash.domain.port.in.*;
import com.example.simplecash.domain.port.out.ClientPersistencePort;
import com.example.simplecash.domain.port.out.CompteCourantPersistencePort;
import com.example.simplecash.domain.port.out.ConseillerPersistencePort;
import com.example.simplecash.domain.port.out.ManagerPersistencePort;

import java.util.List;

public class ConseillerService implements
        GetConseillerUseCase,
        CreateConseillerUseCase,
        UpdateConseillerUseCase,
        DeleteConseillerUseCase,
        CreateClientUseCase,
        UpdateClientUseCase,
        DeleteClientUseCase,
        TransferClientUseCase,
        EffectuerVirementUseCase,
        SimulerCreditUseCase {

    private final ConseillerPersistencePort conseillerPersistencePort;
    private final ClientPersistencePort clientPersistencePort;
    private final ManagerPersistencePort managerPersistencePort;
    private final CompteCourantPersistencePort compteCourantPersistencePort;

    public ConseillerService(ConseillerPersistencePort conseillerPersistencePort,
            ClientPersistencePort clientPersistencePort,
            ManagerPersistencePort managerPersistencePort,
            CompteCourantPersistencePort compteCourantPersistencePort) {
        this.conseillerPersistencePort = conseillerPersistencePort;
        this.clientPersistencePort = clientPersistencePort;
        this.managerPersistencePort = managerPersistencePort;
        this.compteCourantPersistencePort = compteCourantPersistencePort;
    }

    @Override
    public Conseiller getConseillerById(Long id) {
        return conseillerPersistencePort.findById(id)
                .orElseThrow(() -> new ConseillerNotFoundException(id));
    }

    @Override
    public List<Conseiller> getAllConseillers() {
        return conseillerPersistencePort.findAll();
    }

    @Override
    public Conseiller createConseiller(CreateConseillerCommand command) {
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
    public Conseiller updateConseiller(UpdateConseillerCommand command) {
        Conseiller existing = conseillerPersistencePort.findById(command.id())
                .orElseThrow(() -> new ConseillerNotFoundException(command.id()));

        Conseiller updated = Conseiller.builder()
                .id(existing.getId())
                .nom(command.nom() != null ? command.nom() : existing.getNom())
                .prenom(command.prenom() != null ? command.prenom() : existing.getPrenom())
                .email(command.email() != null ? command.email() : existing.getEmail())
                .telephone(command.telephone() != null ? command.telephone() : existing.getTelephone())
                .managerId(existing.getManagerId())
                .clientIds(existing.getClientIds())
                .build();

        return conseillerPersistencePort.save(updated);
    }

    @Override
    public void deleteConseiller(Long id) {
        conseillerPersistencePort.deleteById(id);
    }

    @Override
    public Client createClient(CreateClientCommand command) {
        Conseiller conseiller = conseillerPersistencePort.findById(command.conseillerId())
                .orElseThrow(() -> new ConseillerNotFoundException(command.conseillerId()));

        if (!conseiller.peutAjouterClient()) {
            throw new MaxClientsReachedException(command.conseillerId());
        }

        Client client = Client.builder()
                .nom(command.nom())
                .prenom(command.prenom())
                .adresse(command.adresse())
                .codePostal(command.codePostal())
                .ville(command.ville())
                .telephone(command.telephone())
                .typeClient(command.typeClient())
                .conseillerId(command.conseillerId())
                .build();

        client.validate();
        return clientPersistencePort.save(client);
    }

    @Override
    public Client updateClient(UpdateClientCommand command) {
        Client existing = clientPersistencePort.findById(command.id())
                .orElseThrow(() -> new ClientNotFoundException(command.id()));

        Client updated = Client.builder()
                .id(existing.getId())
                .nom(command.nom() != null ? command.nom() : existing.getNom())
                .prenom(command.prenom() != null ? command.prenom() : existing.getPrenom())
                .adresse(command.adresse() != null ? command.adresse() : existing.getAdresse())
                .codePostal(command.codePostal() != null ? command.codePostal() : existing.getCodePostal())
                .ville(command.ville() != null ? command.ville() : existing.getVille())
                .telephone(command.telephone() != null ? command.telephone() : existing.getTelephone())
                .typeClient(command.typeClient() != null ? command.typeClient() : existing.getTypeClient())
                .conseillerId(existing.getConseillerId())
                .compteCourant(existing.getCompteCourant())
                .compteEpargne(existing.getCompteEpargne())
                .cartes(existing.getCartes())
                .build();

        return clientPersistencePort.save(updated);
    }

    @Override
    public void deleteClient(Long id) {
        clientPersistencePort.deleteById(id);
    }

    @Override
    public Client transferClient(TransferClientCommand command) {
        Client client = clientPersistencePort.findById(command.clientId())
                .orElseThrow(() -> new ClientNotFoundException(command.clientId()));

        Conseiller newConseiller = conseillerPersistencePort.findById(command.newConseillerId())
                .orElseThrow(() -> new ConseillerNotFoundException(command.newConseillerId()));

        if (!newConseiller.peutAjouterClient()) {
            throw new MaxClientsReachedException(command.newConseillerId());
        }

        Client updatedClient = client.withConseillerId(command.newConseillerId());
        return clientPersistencePort.save(updatedClient);
    }

    @Override
    public void effectuerVirement(EffectuerVirementCommand command) {
        Client clientSource = clientPersistencePort.findById(command.clientSourceId())
                .orElseThrow(() -> new ClientNotFoundException(command.clientSourceId()));
        Client clientDest = clientPersistencePort.findById(command.clientDestId())
                .orElseThrow(() -> new ClientNotFoundException(command.clientDestId()));

        CompteCourant compteSource = clientSource.getCompteCourant();
        CompteCourant compteDest = clientDest.getCompteCourant();

        if (compteSource == null || compteDest == null) {
            throw new IllegalStateException("Les deux clients doivent avoir un compte courant");
        }

        double futureSolde = compteSource.getSolde() - command.montant();
        double plafond = clientSource.getTypeClient() == TypeClient.ENTREPRISES ? -50000.0 : -5000.0;
        double decouvertMax = -Math.min(compteSource.getDecouvertAutorise(), Math.abs(plafond));

        if (futureSolde < decouvertMax) {
            throw new InsufficientFundsException("Plafond de découvert dépassé");
        }

        CompteCourant compteSourceUpdated = compteSource.debiter(command.montant());
        CompteCourant compteDestUpdated = compteDest.crediter(command.montant());

        compteCourantPersistencePort.save(compteSourceUpdated);
        compteCourantPersistencePort.save(compteDestUpdated);

        clientPersistencePort.save(clientSource.withCompteCourant(compteSourceUpdated));
        clientPersistencePort.save(clientDest.withCompteCourant(compteDestUpdated));
    }

    @Override
    public SimulationCreditResult simulerCredit(SimulerCreditCommand command) {
        double tauxMensuel = command.tauxAnnuel() / 12.0 / 100.0;
        double assuranceMensuelle = (command.assuranceAnnuel() != null ? command.assuranceAnnuel() : 0.0) / 12.0
                / 100.0;

        double mensualiteHorsAssurance;
        if (tauxMensuel == 0) {
            mensualiteHorsAssurance = command.montant() / command.dureeMois();
        } else {
            double facteur = Math.pow(1 + tauxMensuel, -command.dureeMois());
            mensualiteHorsAssurance = command.montant() * (tauxMensuel / (1 - facteur));
        }

        double mensualite = mensualiteHorsAssurance + command.montant() * assuranceMensuelle;
        double coutTotal = mensualite * command.dureeMois() - command.montant();

        return new SimulationCreditResult(
                command.montant(),
                command.dureeMois(),
                command.tauxAnnuel(),
                command.assuranceAnnuel(),
                Math.round(mensualite * 100.0) / 100.0,
                Math.round(coutTotal * 100.0) / 100.0);
    }
}
