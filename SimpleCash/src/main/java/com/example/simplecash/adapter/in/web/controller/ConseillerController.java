package com.example.simplecash.adapter.in.web.controller;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.adapter.in.web.mapper.ConseillerWebMapper;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/conseillers")
@Tag(name = "Conseillers", description = "Gestion des conseillers et de leurs clients")
public class ConseillerController {

    private final GetConseillerUseCase getConseillerUseCase;
    private final CreateConseillerUseCase createConseillerUseCase;
    private final UpdateConseillerUseCase updateConseillerUseCase;
    private final DeleteConseillerUseCase deleteConseillerUseCase;
    private final CreateClientUseCase createClientUseCase;
    private final UpdateClientUseCase updateClientUseCase;
    private final DeleteClientUseCase deleteClientUseCase;
    private final TransferClientUseCase transferClientUseCase;
    private final EffectuerVirementUseCase effectuerVirementUseCase;
    private final SimulerCreditUseCase simulerCreditUseCase;
    private final ConseillerWebMapper mapper;

    public ConseillerController(GetConseillerUseCase getConseillerUseCase,
            CreateConseillerUseCase createConseillerUseCase,
            UpdateConseillerUseCase updateConseillerUseCase,
            DeleteConseillerUseCase deleteConseillerUseCase,
            CreateClientUseCase createClientUseCase,
            UpdateClientUseCase updateClientUseCase,
            DeleteClientUseCase deleteClientUseCase,
            TransferClientUseCase transferClientUseCase,
            EffectuerVirementUseCase effectuerVirementUseCase,
            SimulerCreditUseCase simulerCreditUseCase,
            ConseillerWebMapper mapper) {
        this.getConseillerUseCase = getConseillerUseCase;
        this.createConseillerUseCase = createConseillerUseCase;
        this.updateConseillerUseCase = updateConseillerUseCase;
        this.deleteConseillerUseCase = deleteConseillerUseCase;
        this.createClientUseCase = createClientUseCase;
        this.updateClientUseCase = updateClientUseCase;
        this.deleteClientUseCase = deleteClientUseCase;
        this.transferClientUseCase = transferClientUseCase;
        this.effectuerVirementUseCase = effectuerVirementUseCase;
        this.simulerCreditUseCase = simulerCreditUseCase;
        this.mapper = mapper;
    }

    @Operation(summary = "Lister les conseillers")
    @GetMapping
    public List<ConseillerResponse> list() {
        return getConseillerUseCase.getAllConseillers().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un conseiller par id")
    @GetMapping("/{id}")
    public ConseillerResponse get(@PathVariable Long id) {
        return mapper.toResponse(getConseillerUseCase.getConseillerById(id));
    }

    @Operation(summary = "Créer un conseiller")
    @PostMapping
    public ResponseEntity<ConseillerResponse> create(@RequestBody CreateConseillerRequest request) {
        Conseiller conseiller = createConseillerUseCase.createConseiller(mapper.toCreateCommand(request));
        return ResponseEntity.created(URI.create("/api/conseillers/" + conseiller.getId()))
                .body(mapper.toResponse(conseiller));
    }

    @Operation(summary = "Modifier un conseiller")
    @PutMapping("/{id}")
    public ConseillerResponse update(@PathVariable Long id, @RequestBody UpdateConseillerRequest request) {
        Conseiller conseiller = updateConseillerUseCase.updateConseiller(mapper.toUpdateCommand(id, request));
        return mapper.toResponse(conseiller);
    }

    @Operation(summary = "Supprimer un conseiller")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteConseillerUseCase.deleteConseiller(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Créer un client pour ce conseiller")
    @PostMapping("/{id}/clients")
    public ResponseEntity<ClientResponse> createClient(@PathVariable Long id,
            @RequestBody CreateClientRequest request) {
        Client client = createClientUseCase.createClient(mapper.toCreateClientCommand(id, request));
        return ResponseEntity.created(URI.create("/api/clients/" + client.getId()))
                .body(mapper.toClientResponse(client));
    }

    @Operation(summary = "Supprimer un client")
    @DeleteMapping("/clients/{clientId}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long clientId) {
        deleteClientUseCase.deleteClient(clientId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Transférer un client vers un autre conseiller")
    @PostMapping("/clients/{clientId}/transfer")
    public ClientResponse transferClient(@PathVariable Long clientId, @RequestBody TransferClientRequest request) {
        Client client = transferClientUseCase.transferClient(mapper.toTransferCommand(clientId, request));
        return mapper.toClientResponse(client);
    }

    @Operation(summary = "Effectuer un virement entre clients")
    @PostMapping("/virements")
    public ResponseEntity<Void> effectuerVirement(@RequestBody VirementRequest request) {
        effectuerVirementUseCase.effectuerVirement(mapper.toVirementCommand(request));
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Simuler un crédit")
    @PostMapping("/simulation-credit")
    public SimulationCreditResponse simulerCredit(@RequestBody SimulationCreditRequest request) {
        return mapper.toSimulationCreditResponse(
                simulerCreditUseCase.simulerCredit(mapper.toSimulerCreditCommand(request)));
    }
}
