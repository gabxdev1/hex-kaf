package br.com.gabxdev.infra.adapters.in.consumer;

import br.com.gabxdev.domain.ports.in.UpdateCustomerInputPort;
import br.com.gabxdev.infra.dto.CustomerMessageConsumer;
import br.com.gabxdev.infra.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReceiveValidatedCpfConsumer {

    private UpdateCustomerInputPort updateCustomerInputPort;

    private final CustomerMapper customerMapper;

//    @KafkaListener(
//            topics = "tp-cpf-validated",
//            groupId = "gabxdev-group"
//    )
    public void receiveValidatedCpf(CustomerMessageConsumer consumerMessage) {
        var customer = customerMapper.toCustomer(consumerMessage);

        updateCustomerInputPort.update(customer, consumerMessage.zipCode());
    }
}
