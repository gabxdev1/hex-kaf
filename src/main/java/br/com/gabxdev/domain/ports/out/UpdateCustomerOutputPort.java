package br.com.gabxdev.domain.ports.out;

import br.com.gabxdev.domain.model.Customer;

public interface UpdateCustomerOutputPort {

    void update(Customer customer);
}
