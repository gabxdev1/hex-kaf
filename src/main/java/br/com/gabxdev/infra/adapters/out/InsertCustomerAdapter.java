package br.com.gabxdev.infra.adapters.out;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.domain.ports.out.InsertCustomerOutputPort;
import br.com.gabxdev.infra.integration.repository.CustomerRepository;
import br.com.gabxdev.infra.integration.repository.entity.CustomerEntity;
import br.com.gabxdev.infra.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InsertCustomerAdapter implements InsertCustomerOutputPort {

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    @Override
    public void insert(Customer customer) {
        var customerEntity = customerMapper.toEntity(customer);

        customerRepository.insert(customerEntity);
    }
}
