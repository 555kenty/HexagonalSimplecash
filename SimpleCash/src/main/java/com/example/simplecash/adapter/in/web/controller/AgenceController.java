package com.example.simplecash.adapter.in.web.controller;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.adapter.in.web.mapper.AgenceWebMapper;
import com.example.simplecash.domain.model.Agence;
import com.example.simplecash.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/agences")
@Tag(name = "Agences", description = "Gestion des agences bancaires")
public class AgenceController {

    private final GetAgenceUseCase getAgenceUseCase;
    private final CreateAgenceUseCase createAgenceUseCase;
    private final UpdateAgenceUseCase updateAgenceUseCase;
    private final DeleteAgenceUseCase deleteAgenceUseCase;
    private final AgenceWebMapper mapper;

    public AgenceController(GetAgenceUseCase getAgenceUseCase,
            CreateAgenceUseCase createAgenceUseCase,
            UpdateAgenceUseCase updateAgenceUseCase,
            DeleteAgenceUseCase deleteAgenceUseCase,
            AgenceWebMapper mapper) {
        this.getAgenceUseCase = getAgenceUseCase;
        this.createAgenceUseCase = createAgenceUseCase;
        this.updateAgenceUseCase = updateAgenceUseCase;
        this.deleteAgenceUseCase = deleteAgenceUseCase;
        this.mapper = mapper;
    }

    @Operation(summary = "Lister les agences")
    @GetMapping
    public List<AgenceResponse> list() {
        return getAgenceUseCase.getAllAgences().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer une agence par id")
    @GetMapping("/{id}")
    public AgenceResponse get(@PathVariable String id) {
        return mapper.toResponse(getAgenceUseCase.getAgenceById(id));
    }

    @Operation(summary = "Créer une agence")
    @PostMapping
    public ResponseEntity<AgenceResponse> create(@RequestBody CreateAgenceRequest request) {
        Agence agence = createAgenceUseCase.createAgence(mapper.toCreateCommand(request));
        return ResponseEntity.created(URI.create("/api/agences/" + agence.getId()))
                .body(mapper.toResponse(agence));
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping("/{id}")
    public AgenceResponse update(@PathVariable String id, @RequestBody UpdateAgenceRequest request) {
        Agence agence = updateAgenceUseCase.updateAgence(mapper.toUpdateCommand(id, request));
        return mapper.toResponse(agence);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        deleteAgenceUseCase.deleteAgence(id);
        return ResponseEntity.noContent().build();
    }
}
