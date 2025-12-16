package com.example.simplecash.adapter.in.web.mapper;

import com.example.simplecash.adapter.in.web.dto.*;
import com.example.simplecash.domain.model.Card;
import com.example.simplecash.domain.port.in.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CardWebMapper {

    CardResponse toResponse(Card card);

    @Mapping(target = "clientId", source = "clientId")
    @Mapping(target = "type", source = "request.type")
    @Mapping(target = "numeroCarte", source = "request.numeroCarte")
    @Mapping(target = "dateExpiration", source = "request.dateExpiration")
    CreateCardUseCase.CreateCardCommand toCreateCommand(Long clientId, CreateCardRequest request);
}
