package com.example.simplecash.domain.port.out;

import com.example.simplecash.domain.model.Manager;

import java.util.List;
import java.util.Optional;

public interface ManagerPersistencePort {

    Manager save(Manager manager);

    Optional<Manager> findById(Long id);

    List<Manager> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);
}
