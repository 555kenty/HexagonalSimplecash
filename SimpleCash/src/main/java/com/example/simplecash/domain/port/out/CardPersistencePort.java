package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.Card;

import java.util.List;
import java.util.Optional;

public interface CardPersistencePort {

    Card save(Card card);

    Optional<Card> findById(Long id);

    List<Card> findAll();

    List<Card> findByClientId(Long clientId);

    void deleteById(Long id);

    boolean existsById(Long id);
}
