package br.com.gabxdev.domain.ports.out;

import br.com.gabxdev.domain.model.Customer;

import java.util.Optional;

public interface FindCustomerByIdOutputPort {

    Optional<Customer> find(String id);
}
