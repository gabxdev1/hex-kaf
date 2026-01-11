package br.com.gabxdev.infra.adapters.out;

import br.com.gabxdev.domain.ports.out.DeleteCustomerOutputPort;
import br.com.gabxdev.infra.integration.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteCustomerAdapter implements DeleteCustomerOutputPort {

    private final CustomerRepository customerRepository;

    @Override
    public void delete(String id) {
        customerRepository.deleteById(id);
    }
}
