package br.com.gabxdev.infra.adapters.out;

import br.com.gabxdev.domain.model.Address;
import br.com.gabxdev.domain.ports.out.FindAddressByZipCodeOutputPort;
import br.com.gabxdev.infra.dto.AddressGetResponse;
import br.com.gabxdev.infra.integration.client.ApiBrasilClient;
import br.com.gabxdev.infra.mapper.AddressMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class FindAddressByZipCodeAdapter implements FindAddressByZipCodeOutputPort {

    private final ApiBrasilClient client;

    private final AddressMapper addressMapper;

    @Override
    public Address find(String zipCode) {
        var addressGetResponse = client.findAddress(zipCode);

        return addressMapper.toAddress(addressGetResponse);
    }
}
