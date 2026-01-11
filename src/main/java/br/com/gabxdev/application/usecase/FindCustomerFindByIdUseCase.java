package br.com.gabxdev.application.usecase;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.domain.ports.in.FindByIdCustomerInputPort;
import br.com.gabxdev.domain.ports.out.FindCustomerByIdOutputPort;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class FindCustomerFindByIdUseCase implements FindByIdCustomerInputPort {
    private final FindCustomerByIdOutputPort findCustomerByIdOutputPort;

    public FindCustomerFindByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort) {
        this.findCustomerByIdOutputPort = findCustomerByIdOutputPort;
    }

    public Customer find(String id) {
        return findCustomerByIdOutputPort.find(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found with id: " + id));
    }
}
