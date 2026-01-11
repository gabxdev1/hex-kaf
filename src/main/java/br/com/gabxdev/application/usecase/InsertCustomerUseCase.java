package br.com.gabxdev.application.usecase;

import br.com.gabxdev.domain.model.Customer;
import br.com.gabxdev.domain.ports.in.InsertCustomerInputPort;
import br.com.gabxdev.domain.ports.out.FindAddressByZipCodeOutputPort;
import br.com.gabxdev.domain.ports.out.InsertCustomerOutputPort;
import br.com.gabxdev.domain.ports.out.SendCpfForValidationOutputPort;

public class InsertCustomerUseCase implements InsertCustomerInputPort {

    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;

    private final InsertCustomerOutputPort insertCustomerOutputPort;

    private final SendCpfForValidationOutputPort sendCpfForValidationOutputPort;

    public InsertCustomerUseCase(FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort, InsertCustomerOutputPort insertCustomerOutputPort, SendCpfForValidationOutputPort sendCpfForValidationOutputPort) {
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.insertCustomerOutputPort = insertCustomerOutputPort;
        this.sendCpfForValidationOutputPort = sendCpfForValidationOutputPort;
    }

    public void insert(Customer customer, String zipCode) {
        var address = findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);
        insertCustomerOutputPort.insert(customer);

        sendCpfForValidationOutputPort.send(customer.getCpf());
    }
}
