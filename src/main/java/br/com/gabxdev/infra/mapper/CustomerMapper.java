package br.com.gabxdev.infra.mapper;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.infra.dto.CustomerGetRequest;
import br.com.gabxdev.infra.dto.CustomerMessageConsumer;
import br.com.gabxdev.infra.dto.CustomerPostRequest;
import br.com.gabxdev.infra.dto.CustomerPutRequest;
import br.com.gabxdev.infra.integration.repository.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Mappings;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerMapper {
    CustomerEntity toEntity(Customer customer);

    Customer toModel(CustomerEntity entity);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "address", ignore = true),
            @Mapping(target = "validCpf", ignore = true),
    })
    Customer toCustomer(CustomerPostRequest customerPostRequest);

    @Mappings({
            @Mapping(target = "address", ignore = true),
            @Mapping(target = "validCpf", ignore = true),
    })
    Customer toCustomer(CustomerPutRequest customerPutRequest);


    @Mappings({
            @Mapping(target = "address", ignore = true),
    })
    Customer toCustomer(CustomerMessageConsumer customerMessageConsumer);

    CustomerGetRequest toCustomerGetRequest(Customer customer);
}
