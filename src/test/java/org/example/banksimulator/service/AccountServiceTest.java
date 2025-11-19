package org.example.banksimulator.service;

import org.example.banksimulator.dto.AccountBalanceResponse;
import org.example.banksimulator.dto.AccountCreationRequest;
import org.example.banksimulator.entity.Account;
import org.example.banksimulator.entity.Customer;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;
    @Mock
    private CustomerService customerService;
    @Mock
    private TransactionService transactionService;

    @InjectMocks
    private AccountService accountService;

    @Test
    void createAccountWithInitialDeposit() throws GlobalException {
        AccountCreationRequest request = AccountCreationRequest.builder()
                .customerId(1L)
                .initialDeposit(BigDecimal.valueOf(100))
                .build();

        Customer customer = new Customer();
        customer.setId(1L);

        Account savedAccount = Account.builder().id(10L).customer(customer).build();

        when(customerService.getCustomerById(1L)).thenReturn(customer);
        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        Account result = accountService.createAccountWithInitialDeposit(request);

        assertEquals(10L, result.getId());
        verify(transactionService).createDeposit(savedAccount, BigDecimal.valueOf(100), "Initial deposit");
    }


    @Test
    void getAccountBalance() throws GlobalException {
        Account account = Account.builder().id(5L).build();

        when(accountRepository.findById(5L)).thenReturn(Optional.of(account));
        when(transactionService.getAccountBalance(5L)).thenReturn(BigDecimal.valueOf(250));

        AccountBalanceResponse response = accountService.getAccountBalance(5L);

        assertEquals(5L, response.getAccountId());
        assertEquals(BigDecimal.valueOf(250), response.getBalance());
    }

}
