package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Agence;

import java.util.List;

public interface GetAgenceUseCase {

    Agence getAgenceById(String id);

    List<Agence> getAllAgences();
}
