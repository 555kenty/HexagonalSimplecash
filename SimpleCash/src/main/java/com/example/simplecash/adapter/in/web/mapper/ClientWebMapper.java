package com.example.simplecash.adapter.in.web.mapper;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.port.in.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientWebMapper {

    @Mapping(target = "compteCourantId", expression = "java(client.getCompteCourant() != null ? client.getCompteCourant().getId() : null)")
    @Mapping(target = "compteEpargneId", expression = "java(client.getCompteEpargne() != null ? client.getCompteEpargne().getId() : null)")
    ClientResponse toResponse(Client client);

    @Mapping(target = "clientId", source = "clientId")
    @Mapping(target = "numeroCompte", source = "request.numeroCompte")
    @Mapping(target = "soldeInitial", source = "request.soldeInitial")
    @Mapping(target = "decouvertAutorise", source = "request.decouvertAutorise")
    AddCompteCourantUseCase.AddCompteCourantCommand toAddCompteCourantCommand(Long clientId,
            AddCompteCourantRequest request);

    @Mapping(target = "clientId", source = "clientId")
    @Mapping(target = "numeroCompte", source = "request.numeroCompte")
    @Mapping(target = "soldeInitial", source = "request.soldeInitial")
    @Mapping(target = "tauxRemuneration", source = "request.tauxRemuneration")
    AddCompteEpargneUseCase.AddCompteEpargneCommand toAddCompteEpargneCommand(Long clientId,
            AddCompteEpargneRequest request);
}
