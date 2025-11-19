package org.example.banksimulator.service;

import org.example.banksimulator.entity.Customer;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void getCustomerById_whenCustomerExists_returnsCustomer() throws GlobalException {
        Customer customer = Customer.builder().id(42L).name("Alice").build();
        when(customerRepository.findById(42L)).thenReturn(Optional.of(customer));

        Customer result = customerService.getCustomerById(42L);

        assertNotNull(result);
        assertEquals(42L, result.getId());
        assertEquals("Alice", result.getName());
        verify(customerRepository).findById(42L);
        verifyNoMoreInteractions(customerRepository);
    }
}
