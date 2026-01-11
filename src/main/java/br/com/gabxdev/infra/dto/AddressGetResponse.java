package br.com.gabxdev.infra.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AddressGetResponse(
        String city,

        String street,

        String state,

        String cep
) {
}
