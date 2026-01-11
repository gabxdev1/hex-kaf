package br.com.gabxdev.domain.ports.in;

import br.com.gabxdev.domain.model.Customer;

public interface FindByIdCustomerInputPort {

    Customer find(String id);
}
