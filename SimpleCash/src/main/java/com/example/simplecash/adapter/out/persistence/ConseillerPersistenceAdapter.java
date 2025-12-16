package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.ConseillerEntity;
import com.example.simplecash.adapter.out.persistence.entity.ManagerEntity;
import com.example.simplecash.adapter.out.persistence.mapper.ConseillerPersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.ConseillerJpaRepository;
import com.example.simplecash.adapter.out.persistence.repository.ManagerJpaRepository;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.port.out.ConseillerPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ConseillerPersistenceAdapter implements ConseillerPersistencePort {

    private final ConseillerJpaRepository repository;
    private final ManagerJpaRepository managerRepository;
    private final ConseillerPersistenceMapper mapper;

    public ConseillerPersistenceAdapter(ConseillerJpaRepository repository,
            ManagerJpaRepository managerRepository,
            ConseillerPersistenceMapper mapper) {
        this.repository = repository;
        this.managerRepository = managerRepository;
        this.mapper = mapper;
    }

    @Override
    public Conseiller save(Conseiller conseiller) {
        ConseillerEntity entity = mapper.toEntity(conseiller);

        if (conseiller.getManagerId() != null) {
            ManagerEntity manager = managerRepository.findById(conseiller.getManagerId()).orElse(null);
            entity.setManager(manager);
        }

        ConseillerEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Conseiller> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Conseiller> findAll() {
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
