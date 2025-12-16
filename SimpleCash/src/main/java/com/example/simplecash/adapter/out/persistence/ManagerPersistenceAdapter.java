package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.ManagerEntity;
import com.example.simplecash.adapter.out.persistence.mapper.ManagerPersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.ManagerJpaRepository;
import com.example.simplecash.domain.model.Manager;
import com.example.simplecash.domain.port.out.ManagerPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ManagerPersistenceAdapter implements ManagerPersistencePort {

    private final ManagerJpaRepository repository;
    private final ManagerPersistenceMapper mapper;

    public ManagerPersistenceAdapter(ManagerJpaRepository repository, ManagerPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Manager save(Manager manager) {
        ManagerEntity entity = mapper.toEntity(manager);
        ManagerEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Manager> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Manager> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }
}
