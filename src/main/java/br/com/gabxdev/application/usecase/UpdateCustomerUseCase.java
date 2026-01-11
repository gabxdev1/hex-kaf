package br.com.gabxdev.application.usecase;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.domain.ports.in.FindByIdCustomerInputPort;
import br.com.gabxdev.domain.ports.in.UpdateCustomerInputPort;
import br.com.gabxdev.domain.ports.out.FindAddressByZipCodeOutputPort;
import br.com.gabxdev.domain.ports.out.UpdateCustomerOutputPort;

public class UpdateCustomerUseCase implements UpdateCustomerInputPort {

    private final FindByIdCustomerInputPort findByIdCustomerInputPort;

    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;

    private final UpdateCustomerOutputPort updateCustomerOutputPort;

    public UpdateCustomerUseCase(FindByIdCustomerInputPort findByIdCustomerInputPort, FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort, UpdateCustomerOutputPort updateCustomerOutputPort) {
        this.findByIdCustomerInputPort = findByIdCustomerInputPort;
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.updateCustomerOutputPort = updateCustomerOutputPort;
    }

    public void update(Customer customer, String zipCode) {
        var existingCustomer = findByIdCustomerInputPort.find(customer.getId());

        if (!zipCode.equals(existingCustomer.getAddress().getZipCode())) {
            var newAddress = findAddressByZipCodeOutputPort.find(zipCode);
            existingCustomer.setAddress(newAddress);
        }

        existingCustomer.setName(customer.getName());
        existingCustomer.setCpf(customer.getCpf());

        updateCustomerOutputPort.update(existingCustomer);
    }
}
