package br.com.gabxdev.infra.adapters.out;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.domain.ports.out.FindCustomerByIdOutputPort;
import br.com.gabxdev.infra.integration.repository.CustomerRepository;
import br.com.gabxdev.infra.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FindCustomerByIdAdapter implements FindCustomerByIdOutputPort {

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    @Override
    public Optional<Customer> find(String id) {
        return customerRepository.findById(id)
                .map(customerMapper::toModel);
    }
}
