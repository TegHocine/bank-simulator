package org.example.banksimulator.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.example.banksimulator.dto.AccountBalanceResponse;
import org.example.banksimulator.dto.AccountCreationRequest;
import org.example.banksimulator.entity.Account;
import org.example.banksimulator.entity.Customer;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerService customerService;
    private final TransactionService transactionService;

    public AccountService(
            AccountRepository accountRepository,
            CustomerService customerService,
            TransactionService transactionService
    ) {
        this.accountRepository = accountRepository;
        this.customerService = customerService;
        this.transactionService = transactionService;
    }


    @Transactional
    public Account createAccountWithInitialDeposit(AccountCreationRequest accountCreationRequest) throws GlobalException {
        log.info("Account creation started for customerId={}", accountCreationRequest.getCustomerId());
        Customer customer = customerService.getCustomerById(accountCreationRequest.getCustomerId());

        if (accountCreationRequest.getInitialDeposit().compareTo(BigDecimal.ZERO) <= 0) {
            throw new GlobalException(HttpStatus.BAD_REQUEST, "Initial deposit must be greater than zero");
        }

        Account account = accountRepository.save(
                Account.builder()
                        .customer(customer)
                        .build()
        );
        log.info("Account created: id={}", account.getId());

        transactionService.createDeposit(
                account,
                accountCreationRequest.getInitialDeposit(),
                "Initial deposit"
        );

        log.info("Account creation completed successfully for accountId={}", account.getId());
        return account;
    }

    public AccountBalanceResponse getAccountBalance(Long accountId) throws GlobalException {
        Account account = getAccountById(accountId);
        BigDecimal balance = transactionService.getAccountBalance(account.getId());
        log.info("Returning balance for accountId={} | balance={}", accountId, balance);
        return AccountBalanceResponse.builder()
                .accountId(account.getId())
                .balance(balance)
                .build();
    }

    public Account getAccountById(Long accountId) throws GlobalException {
        return accountRepository.findById(accountId).orElseThrow(() -> new GlobalException(HttpStatus.NOT_FOUND, "No account found with ID: " + accountId));
    }
}
