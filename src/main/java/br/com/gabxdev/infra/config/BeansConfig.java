package br.com.gabxdev.infra.config;

import br.com.gabxdev.application.usecase.DeleteCustomerUseCase;
import br.com.gabxdev.application.usecase.FindCustomerFindByIdUseCase;
import br.com.gabxdev.application.usecase.InsertCustomerUseCase;
import br.com.gabxdev.application.usecase.UpdateCustomerUseCase;
import br.com.gabxdev.domain.ports.in.DeleteCustomerInputPort;
import br.com.gabxdev.domain.ports.in.FindByIdCustomerInputPort;
import br.com.gabxdev.domain.ports.in.InsertCustomerInputPort;
import br.com.gabxdev.domain.ports.in.UpdateCustomerInputPort;
import br.com.gabxdev.domain.ports.out.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {
    @Bean
    InsertCustomerInputPort insertCustomerInputPort(FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort,
                                                    InsertCustomerOutputPort insertCustomerOutputPort,
                                                    SendCpfForValidationOutputPort sendCpfForValidationOutputPort) {
        return new InsertCustomerUseCase(findAddressByZipCodeOutputPort,
                insertCustomerOutputPort,
                sendCpfForValidationOutputPort);
    }

    @Bean
    FindByIdCustomerInputPort findByIdCustomerInputPort(FindCustomerByIdOutputPort findCustomerByIdOutputPort) {
        return new FindCustomerFindByIdUseCase(findCustomerByIdOutputPort);
    }

    @Bean
    UpdateCustomerInputPort updateCustomerInputPort(FindByIdCustomerInputPort findByIdCustomerInputPort,
                                                    FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort,
                                                    UpdateCustomerOutputPort updateCustomerOutputPort) {
        return new UpdateCustomerUseCase(findByIdCustomerInputPort, findAddressByZipCodeOutputPort, updateCustomerOutputPort);
    }

    @Bean
    DeleteCustomerInputPort deleteCustomerInputPort(DeleteCustomerOutputPort deleteCustomerOutputPort) {
        return new DeleteCustomerUseCase(deleteCustomerOutputPort);
    }
}
