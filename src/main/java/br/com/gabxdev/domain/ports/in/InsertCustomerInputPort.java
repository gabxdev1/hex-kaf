package br.com.gabxdev.domain.ports.in;

import br.com.gabxdev.domain.model.Customer;

public interface InsertCustomerInputPort {

    void insert(Customer customer, String zipCode);
}
