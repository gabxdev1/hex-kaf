package br.com.gabxdev.infra.dto;

public record CustomerGetRequest(
        String name,

        String cpf,

        AddressGetRequest address
) {
}
