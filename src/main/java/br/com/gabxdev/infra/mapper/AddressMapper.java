package br.com.gabxdev.infra.mapper;

import br.com.gabxdev.domain.model.Address;
import br.com.gabxdev.infra.dto.AddressGetResponse;
import br.com.gabxdev.infra.integration.repository.entity.AddressEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AddressMapper {

    @Mapping(target = "zipCode", source = "addressGetResponse.cep")
    Address toAddress(AddressGetResponse addressGetResponse);

    Address toModel(AddressEntity addressEntity);

    AddressEntity toEntity(Address address);
}
