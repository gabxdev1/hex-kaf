package br.com.gabxdev.infra.adapters.out;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.domain.ports.out.UpdateCustomerOutputPort;
import br.com.gabxdev.infra.integration.repository.CustomerRepository;
import br.com.gabxdev.infra.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    @Override
    public void update(Customer customer) {
        var customerEntity = customerMapper.toEntity(customer);

        customerRepository.save(customerEntity);
    }
}
