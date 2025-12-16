package com.example.simplecash.adapter.out.persistence.mapper;

import com.example.simplecash.adapter.out.persistence.entity.*;
import com.example.simplecash.domain.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ClientPersistenceMapper {

    @Mapping(target = "conseillerId", source = "conseiller.id")
    @Mapping(target = "compteCourant", source = "compteCourant", qualifiedByName = "toCompteCourantDomain")
    @Mapping(target = "compteEpargne", source = "compteEpargne", qualifiedByName = "toCompteEpargneDomain")
    @Mapping(target = "cartes", source = "cartes", qualifiedByName = "toCardListDomain")
    @Mapping(target = "typeClient", source = "typeClient")
    Client toDomain(ClientEntity entity);

    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "compteCourant", source = "compteCourant", qualifiedByName = "toCompteCourantEntity")
    @Mapping(target = "compteEpargne", source = "compteEpargne", qualifiedByName = "toCompteEpargneEntity")
    @Mapping(target = "cartes", ignore = true)
    @Mapping(target = "typeClient", source = "typeClient")
    ClientEntity toEntity(Client domain);

    default TypeClient mapTypeClient(TypeClientEntity entity) {
        if (entity == null)
            return null;
        return TypeClient.valueOf(entity.name());
    }

    default TypeClientEntity mapTypeClientEntity(TypeClient domain) {
        if (domain == null)
            return null;
        return TypeClientEntity.valueOf(domain.name());
    }

    @Named("toCompteCourantDomain")
    default CompteCourant toCompteCourantDomain(CompteCourantEntity entity) {
        if (entity == null)
            return null;
        return CompteCourant.builder()
                .id(entity.getId())
                .numeroCompte(entity.getNumeroCompte())
                .solde(entity.getSolde())
                .dateOuverture(entity.getDateOuverture())
                .decouvertAutorise(entity.getDecouvertAutorise())
                .build();
    }

    @Named("toCompteCourantEntity")
    default CompteCourantEntity toCompteCourantEntity(CompteCourant domain) {
        if (domain == null)
            return null;
        return CompteCourantEntity.builder()
                .id(domain.getId())
                .numeroCompte(domain.getNumeroCompte())
                .solde(domain.getSolde())
                .dateOuverture(domain.getDateOuverture())
                .decouvertAutorise(domain.getDecouvertAutorise())
                .build();
    }

    @Named("toCompteEpargneDomain")
    default CompteEpargne toCompteEpargneDomain(CompteEpargneEntity entity) {
        if (entity == null)
            return null;
        return CompteEpargne.builder()
                .id(entity.getId())
                .numeroCompte(entity.getNumeroCompte())
                .solde(entity.getSolde())
                .dateOuverture(entity.getDateOuverture())
                .tauxRemuneration(entity.getTauxRemuneration())
                .build();
    }

    @Named("toCompteEpargneEntity")
    default CompteEpargneEntity toCompteEpargneEntity(CompteEpargne domain) {
        if (domain == null)
            return null;
        return CompteEpargneEntity.builder()
                .id(domain.getId())
                .numeroCompte(domain.getNumeroCompte())
                .solde(domain.getSolde())
                .dateOuverture(domain.getDateOuverture())
                .tauxRemuneration(domain.getTauxRemuneration())
                .build();
    }

    @Named("toCardListDomain")
    default List<Card> toCardListDomain(List<CardEntity> entities) {
        if (entities == null)
            return List.of();
        return entities.stream()
                .map(this::toCardDomain)
                .collect(Collectors.toList());
    }

    default Card toCardDomain(CardEntity entity) {
        if (entity == null)
            return null;
        return Card.builder()
                .id(entity.getId())
                .type(entity.getType() != null ? TypeCard.valueOf(entity.getType().name()) : null)
                .numeroCarte(entity.getNumeroCarte())
                .dateExpiration(entity.getDateExpiration())
                .clientId(entity.getClient() != null ? entity.getClient().getId() : null)
                .build();
    }
}
