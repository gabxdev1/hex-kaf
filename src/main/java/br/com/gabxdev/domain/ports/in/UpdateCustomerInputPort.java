package br.com.gabxdev.domain.ports.in;

import br.com.gabxdev.domain.model.Customer;

public interface UpdateCustomerInputPort {
    void update(Customer customer, String zipCode);
}
