package com.example.simplecash.adapter.in.web.controller;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.adapter.in.web.mapper.ManagerWebMapper;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.model.Manager;
import com.example.simplecash.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/managers")
@Tag(name = "Managers", description = "Gestion des managers")
public class ManagerController {

    private final GetManagerUseCase getManagerUseCase;
    private final CreateManagerUseCase createManagerUseCase;
    private final UpdateManagerUseCase updateManagerUseCase;
    private final DeleteManagerUseCase deleteManagerUseCase;
    private final AddConseillerToManagerUseCase addConseillerToManagerUseCase;
    private final AuditerComptesUseCase auditerComptesUseCase;
    private final ManagerWebMapper mapper;

    public ManagerController(GetManagerUseCase getManagerUseCase,
            CreateManagerUseCase createManagerUseCase,
            UpdateManagerUseCase updateManagerUseCase,
            DeleteManagerUseCase deleteManagerUseCase,
            AddConseillerToManagerUseCase addConseillerToManagerUseCase,
            AuditerComptesUseCase auditerComptesUseCase,
            ManagerWebMapper mapper) {
        this.getManagerUseCase = getManagerUseCase;
        this.createManagerUseCase = createManagerUseCase;
        this.updateManagerUseCase = updateManagerUseCase;
        this.deleteManagerUseCase = deleteManagerUseCase;
        this.addConseillerToManagerUseCase = addConseillerToManagerUseCase;
        this.auditerComptesUseCase = auditerComptesUseCase;
        this.mapper = mapper;
    }

    @Operation(summary = "Lister les managers")
    @GetMapping
    public List<ManagerResponse> list() {
        return getManagerUseCase.getAllManagers().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un manager par id")
    @GetMapping("/{id}")
    public ManagerResponse get(@PathVariable Long id) {
        return mapper.toResponse(getManagerUseCase.getManagerById(id));
    }

    @Operation(summary = "Créer un manager")
    @PostMapping
    public ResponseEntity<ManagerResponse> create(@RequestBody CreateManagerRequest request) {
        Manager manager = createManagerUseCase.createManager(mapper.toCreateCommand(request));
        return ResponseEntity.created(URI.create("/api/managers/" + manager.getId()))
                .body(mapper.toResponse(manager));
    }

    @Operation(summary = "Modifier un manager")
    @PutMapping("/{id}")
    public ManagerResponse update(@PathVariable Long id, @RequestBody UpdateManagerRequest request) {
        Manager manager = updateManagerUseCase.updateManager(mapper.toUpdateCommand(id, request));
        return mapper.toResponse(manager);
    }

    @Operation(summary = "Supprimer un manager")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteManagerUseCase.deleteManager(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Ajouter un conseiller au manager")
    @PostMapping("/{id}/conseillers")
    public ResponseEntity<ConseillerResponse> addConseiller(@PathVariable Long id,
            @RequestBody CreateConseillerRequest request) {
        Conseiller conseiller = addConseillerToManagerUseCase
                .addConseillerToManager(mapper.toAddConseillerCommand(id, request));
        return ResponseEntity.created(URI.create("/api/conseillers/" + conseiller.getId()))
                .body(mapper.toConseillerResponse(conseiller));
    }

    @Operation(summary = "Auditer les comptes (anomalies de découvert)")
    @GetMapping("/audit")
    public List<String> auditerComptes() {
        return auditerComptesUseCase.auditerComptes();
    }
}
