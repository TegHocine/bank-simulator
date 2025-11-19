package org.example.banksimulator.service;

import org.example.banksimulator.entity.Customer;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer getCustomerById(Long id) throws GlobalException {
        return customerRepository.findById(id).orElseThrow(
                () -> new GlobalException(HttpStatus.NOT_FOUND, "No customer found for customerId=" + id)
        );
    }
}
