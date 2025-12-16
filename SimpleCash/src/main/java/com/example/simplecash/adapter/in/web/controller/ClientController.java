package com.example.simplecash.adapter.in.web.controller;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.adapter.in.web.mapper.ClientWebMapper;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "Clients", description = "Gestion des clients et de leurs comptes")
public class ClientController {

    private final GetClientUseCase getClientUseCase;
    private final AddCompteCourantUseCase addCompteCourantUseCase;
    private final AddCompteEpargneUseCase addCompteEpargneUseCase;
    private final ClientWebMapper mapper;

    public ClientController(GetClientUseCase getClientUseCase,
            AddCompteCourantUseCase addCompteCourantUseCase,
            AddCompteEpargneUseCase addCompteEpargneUseCase,
            ClientWebMapper mapper) {
        this.getClientUseCase = getClientUseCase;
        this.addCompteCourantUseCase = addCompteCourantUseCase;
        this.addCompteEpargneUseCase = addCompteEpargneUseCase;
        this.mapper = mapper;
    }

    @Operation(summary = "Lister les clients")
    @GetMapping
    public List<ClientResponse> list() {
        return getClientUseCase.getAllClients().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un client par id")
    @GetMapping("/{id}")
    public ClientResponse get(@PathVariable Long id) {
        return mapper.toResponse(getClientUseCase.getClientById(id));
    }

    @Operation(summary = "Ajouter un compte courant au client")
    @PostMapping("/{id}/compte-courant")
    public ClientResponse addCompteCourant(@PathVariable Long id, @RequestBody AddCompteCourantRequest request) {
        Client client = addCompteCourantUseCase.addCompteCourant(mapper.toAddCompteCourantCommand(id, request));
        return mapper.toResponse(client);
    }

    @Operation(summary = "Ajouter un compte épargne au client")
    @PostMapping("/{id}/compte-epargne")
    public ClientResponse addCompteEpargne(@PathVariable Long id, @RequestBody AddCompteEpargneRequest request) {
        Client client = addCompteEpargneUseCase.addCompteEpargne(mapper.toAddCompteEpargneCommand(id, request));
        return mapper.toResponse(client);
    }
}
