package com.example.simplecash.domain.port.in;

import com.example.simplecash.domain.model.Manager;

import java.util.List;

public interface GetManagerUseCase {

    Manager getManagerById(Long id);

    List<Manager> getAllManagers();
}
