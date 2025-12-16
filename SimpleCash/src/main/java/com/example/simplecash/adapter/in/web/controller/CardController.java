package com.example.simplecash.adapter.in.web.controller;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.adapter.in.web.mapper.CardWebMapper;
import com.example.simplecash.domain.model.Card;
import com.example.simplecash.domain.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cards")
@Tag(name = "Cartes", description = "Gestion des cartes bancaires")
public class CardController {

    private final GetCardUseCase getCardUseCase;
    private final CreateCardUseCase createCardUseCase;
    private final DeleteCardUseCase deleteCardUseCase;
    private final CardWebMapper mapper;

    public CardController(GetCardUseCase getCardUseCase,
            CreateCardUseCase createCardUseCase,
            DeleteCardUseCase deleteCardUseCase,
            CardWebMapper mapper) {
        this.getCardUseCase = getCardUseCase;
        this.createCardUseCase = createCardUseCase;
        this.deleteCardUseCase = deleteCardUseCase;
        this.mapper = mapper;
    }

    @Operation(summary = "Lister les cartes")
    @GetMapping
    public List<CardResponse> list() {
        return getCardUseCase.getAllCards().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer une carte par id")
    @GetMapping("/{id}")
    public CardResponse get(@PathVariable Long id) {
        return mapper.toResponse(getCardUseCase.getCardById(id));
    }

    @Operation(summary = "Créer une carte pour un client")
    @PostMapping("/client/{clientId}")
    public ResponseEntity<CardResponse> create(@PathVariable Long clientId, @RequestBody CreateCardRequest request) {
        Card card = createCardUseCase.createCard(mapper.toCreateCommand(clientId, request));
        return ResponseEntity.created(URI.create("/api/cards/" + card.getId()))
                .body(mapper.toResponse(card));
    }

    @Operation(summary = "Supprimer une carte")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteCardUseCase.deleteCard(id);
        return ResponseEntity.noContent().build();
    }
}
