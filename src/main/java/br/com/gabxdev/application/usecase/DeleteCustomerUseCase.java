package br.com.gabxdev.application.usecase;

import br.com.gabxdev.domain.ports.in.DeleteCustomerInputPort;
import br.com.gabxdev.domain.ports.out.DeleteCustomerOutputPort;

public class DeleteCustomerUseCase implements DeleteCustomerInputPort {

    private final DeleteCustomerOutputPort deleteCustomerOutputPort;

    public DeleteCustomerUseCase(DeleteCustomerOutputPort deleteCustomerOutputPort) {
        this.deleteCustomerOutputPort = deleteCustomerOutputPort;
    }

    @Override
    public void delete(String customerId) {
        this.deleteCustomerOutputPort.delete(customerId);
    }
}
