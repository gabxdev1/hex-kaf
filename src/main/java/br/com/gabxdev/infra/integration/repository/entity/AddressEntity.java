package br.com.gabxdev.infra.integration.repository.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AddressEntity {

    private String zipCode;

    private String street;

    private String city;

    private String state;
}
