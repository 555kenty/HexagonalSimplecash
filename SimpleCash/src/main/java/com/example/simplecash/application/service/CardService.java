package com.example.simplecash.application.service;

import com.example.simplecash.domain.exception.CardNotFoundException;
import com.example.simplecash.domain.exception.ClientNotFoundException;
import com.example.simplecash.domain.exception.MaxCardsReachedException;
import com.example.simplecash.domain.model.Card;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.port.in.*;
import com.example.simplecash.domain.port.out.CardPersistencePort;
import com.example.simplecash.domain.port.out.ClientPersistencePort;

import java.util.List;

public class CardService implements
        GetCardUseCase,
        CreateCardUseCase,
        DeleteCardUseCase {

    private final CardPersistencePort cardPersistencePort;
    private final ClientPersistencePort clientPersistencePort;

    public CardService(CardPersistencePort cardPersistencePort,
            ClientPersistencePort clientPersistencePort) {
        this.cardPersistencePort = cardPersistencePort;
        this.clientPersistencePort = clientPersistencePort;
    }

    @Override
    public Card getCardById(Long id) {
        return cardPersistencePort.findById(id)
                .orElseThrow(() -> new CardNotFoundException(id));
    }

    @Override
    public List<Card> getAllCards() {
        return cardPersistencePort.findAll();
    }

    @Override
    public Card createCard(CreateCardCommand command) {
        Client client = clientPersistencePort.findById(command.clientId())
                .orElseThrow(() -> new ClientNotFoundException(command.clientId()));

        List<Card> existingCards = cardPersistencePort.findByClientId(command.clientId());
        if (existingCards.size() >= 2) {
            throw new MaxCardsReachedException(command.clientId());
        }

        Card card = Card.builder()
                .type(command.type())
                .numeroCarte(command.numeroCarte())
                .dateExpiration(command.dateExpiration())
                .clientId(command.clientId())
                .build();

        card.validate();
        return cardPersistencePort.save(card);
    }

    @Override
    public void deleteCard(Long id) {
        cardPersistencePort.deleteById(id);
    }
}
