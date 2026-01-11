package br.com.gabxdev.domain.ports.out;

import br.com.gabxdev.domain.model.Customer;

public interface InsertCustomerOutputPort {

    void insert(Customer customer);
}
