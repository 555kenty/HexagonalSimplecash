package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Client;

import java.util.List;

public interface GetClientUseCase {

    Client getClientById(Long id);

    List<Client> getAllClients();
}
