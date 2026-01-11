package br.com.gabxdev.infra.dto;

public record CustomerMessageConsumer(
        String id,

        String name,

        String zipCode,

        String cpf,

        Boolean validCpf
) {
}
