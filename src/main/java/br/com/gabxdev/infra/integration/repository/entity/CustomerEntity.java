package br.com.gabxdev.infra.integration.repository.entity;


import br.com.gabxdev.domain.model.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document(collection = "customers")
public class CustomerEntity {

    @Id
    private String id;

    private String name;

    private Address address;

    private String cpf;

    private Boolean validCpf;
}
