package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientPersistencePort {

    Client save(Client client);

    Optional<Client> findById(Long id);

    List<Client> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);
}
