package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Card;

import java.util.List;

public interface GetCardUseCase {

    Card getCardById(Long id);

    List<Card> getAllCards();
}
