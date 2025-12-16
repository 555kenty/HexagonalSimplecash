package com.example.simplecash.adapter.in.web.mapper;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.domain.model.Client;
import com.example.simplecash.domain.model.Conseiller;
import com.example.simplecash.domain.port.in.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConseillerWebMapper {

    ConseillerResponse toResponse(Conseiller conseiller);

    CreateConseillerUseCase.CreateConseillerCommand toCreateCommand(CreateConseillerRequest request);

    @Mapping(target = "id", source = "id")
    UpdateConseillerUseCase.UpdateConseillerCommand toUpdateCommand(Long id, UpdateConseillerRequest request);

    @Mapping(target = "conseillerId", source = "conseillerId")
    CreateClientUseCase.CreateClientCommand toCreateClientCommand(Long conseillerId, CreateClientRequest request);

    @Mapping(target = "clientId", source = "clientId")
    @Mapping(target = "newConseillerId", source = "request.newConseillerId")
    TransferClientUseCase.TransferClientCommand toTransferCommand(Long clientId, TransferClientRequest request);

    EffectuerVirementUseCase.EffectuerVirementCommand toVirementCommand(VirementRequest request);

    SimulerCreditUseCase.SimulerCreditCommand toSimulerCreditCommand(SimulationCreditRequest request);

    SimulationCreditResponse toSimulationCreditResponse(SimulerCreditUseCase.SimulationCreditResult result);

    @Mapping(target = "compteCourantId", expression = "java(client.getCompteCourant() != null ? client.getCompteCourant().getId() : null)")
    @Mapping(target = "compteEpargneId", expression = "java(client.getCompteEpargne() != null ? client.getCompteEpargne().getId() : null)")
    ClientResponse toClientResponse(Client client);
}
