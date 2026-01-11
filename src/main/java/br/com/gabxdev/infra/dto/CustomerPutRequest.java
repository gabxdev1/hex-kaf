package br.com.gabxdev.infra.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record CustomerPutRequest(

        @NotBlank
        String id,

        @NotBlank
        String name,

        @NotBlank
        @CPF
        String cpf,

        @NotBlank
        @Size(min = 8, max = 8)
        String zipCode
) {
}
