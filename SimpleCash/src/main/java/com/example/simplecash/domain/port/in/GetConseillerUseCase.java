package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Conseiller;

import java.util.List;

public interface GetConseillerUseCase {

    Conseiller getConseillerById(Long id);

    List<Conseiller> getAllConseillers();
}
