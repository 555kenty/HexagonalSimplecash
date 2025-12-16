package com.example.simplecash.adapter.out.persistence.mapper;

import com.example.simplecash.adapter.out.persistence.entity.CardEntity;
import com.example.simplecash.adapter.out.persistence.entity.TypeCardEntity;
import com.example.simplecash.domain.model.Card;
import com.example.simplecash.domain.model.TypeCard;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CardPersistenceMapper {

    @Mapping(target = "clientId", source = "client.id")
    @Mapping(target = "type", source = "type")
    Card toDomain(CardEntity entity);

    @Mapping(target = "client", ignore = true)
    @Mapping(target = "type", source = "type")
    CardEntity toEntity(Card domain);

    default TypeCard mapTypeCard(TypeCardEntity entity) {
        if (entity == null)
            return null;
        return TypeCard.valueOf(entity.name());
    }

    default TypeCardEntity mapTypeCardEntity(TypeCard domain) {
        if (domain == null)
            return null;
        return TypeCardEntity.valueOf(domain.name());
    }
}
