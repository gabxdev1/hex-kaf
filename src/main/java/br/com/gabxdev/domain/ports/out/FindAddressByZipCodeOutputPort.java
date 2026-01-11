package br.com.gabxdev.domain.ports.out;

import br.com.gabxdev.domain.model.Address;

public interface FindAddressByZipCodeOutputPort {
    Address find(String zipCode);
}
