package com.example.simplecash.adapter.out.persistence;

import com.example.simplecash.adapter.out.persistence.entity.CardEntity;
import com.example.simplecash.adapter.out.persistence.entity.ClientEntity;
import com.example.simplecash.adapter.out.persistence.mapper.CardPersistenceMapper;
import com.example.simplecash.adapter.out.persistence.repository.CardJpaRepository;
import com.example.simplecash.adapter.out.persistence.repository.ClientJpaRepository;
import com.example.simplecash.domain.model.Card;
import com.example.simplecash.domain.port.out.CardPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class CardPersistenceAdapter implements CardPersistencePort {

    private final CardJpaRepository repository;
    private final ClientJpaRepository clientRepository;
    private final CardPersistenceMapper mapper;

    public CardPersistenceAdapter(CardJpaRepository repository,
            ClientJpaRepository clientRepository,
            CardPersistenceMapper mapper) {
        this.repository = repository;
        this.clientRepository = clientRepository;
        this.mapper = mapper;
    }

    @Override
    public Card save(Card card) {
        CardEntity entity = mapper.toEntity(card);

        if (card.getClientId() != null) {
            ClientEntity client = clientRepository.findById(card.getClientId()).orElse(null);
            entity.setClient(client);
        }

        CardEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Card> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Card> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Card> findByClientId(Long clientId) {
        return repository.findByClientId(clientId).stream()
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
