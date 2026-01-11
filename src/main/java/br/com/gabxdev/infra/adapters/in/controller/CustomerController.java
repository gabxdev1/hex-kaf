package br.com.gabxdev.infra.adapters.in.controller;

import br.com.gabxdev.domain.ports.in.DeleteCustomerInputPort;
import br.com.gabxdev.domain.ports.in.FindByIdCustomerInputPort;
import br.com.gabxdev.domain.ports.in.InsertCustomerInputPort;
import br.com.gabxdev.domain.ports.in.UpdateCustomerInputPort;
import br.com.gabxdev.infra.dto.CustomerGetRequest;
import br.com.gabxdev.infra.dto.CustomerPostRequest;
import br.com.gabxdev.infra.dto.CustomerPutRequest;
import br.com.gabxdev.infra.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final InsertCustomerInputPort insertCustomerInputPort;
    private final FindByIdCustomerInputPort findByIdCustomerInputPort;
    private final UpdateCustomerInputPort updateCustomerInputPort;
    private final DeleteCustomerInputPort deleteCustomerInputPort;

    private final CustomerMapper customerMapper;

    @PostMapping
    public ResponseEntity<Void> insert(@RequestBody CustomerPostRequest request) {
        var customer = customerMapper.toCustomer(request);

        insertCustomerInputPort.insert(customer, request.zipCode());

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerGetRequest> findById(@PathVariable String id) {
        var customer = findByIdCustomerInputPort.find(id);

        var customerGetRequest = customerMapper.toCustomerGetRequest(customer);

        return ResponseEntity.ok(customerGetRequest);
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody CustomerPutRequest request) {
        var customer = customerMapper.toCustomer(request);

        updateCustomerInputPort.update(customer, request.zipCode());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        deleteCustomerInputPort.delete(id);

        return ResponseEntity.noContent().build();
    }
}
