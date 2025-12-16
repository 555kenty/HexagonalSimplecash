package com.example.simplecash.adapter.out.persistence.mapper;

import com.example.simplecash.adapter.out.persistence.entity.CompteCourantEntity;
import com.example.simplecash.adapter.out.persistence.entity.CompteEpargneEntity;
import com.example.simplecash.domain.model.CompteCourant;
import com.example.simplecash.domain.model.CompteEpargne;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ComptePersistenceMapper {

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
}
