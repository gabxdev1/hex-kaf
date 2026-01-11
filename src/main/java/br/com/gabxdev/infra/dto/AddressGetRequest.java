package br.com.gabxdev.infra.dto;

public record AddressGetRequest(
        String zipCode,

        String city,

        String street,

        String state
) {
}
