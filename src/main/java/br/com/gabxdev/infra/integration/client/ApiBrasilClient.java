package br.com.gabxdev.infra.integration.client;

import br.com.gabxdev.infra.dto.AddressGetResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class ApiBrasilClient {

    private final RestClient brasilApiRestClient;

    public AddressGetResponse findAddress(String zipCode) {
        return brasilApiRestClient
                .get()
                .uri("/{cep}", zipCode)
                .retrieve()
                .body(AddressGetResponse.class);
    }
}
