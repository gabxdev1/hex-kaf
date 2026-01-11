package br.com.gabxdev.domain.ports.out;

public interface SendCpfForValidationOutputPort {
    void send(String cpf);
}
