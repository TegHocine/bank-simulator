package org.example.banksimulator.controller;

import jakarta.validation.Valid;
import org.example.banksimulator.dto.AccountBalanceResponse;
import org.example.banksimulator.dto.AccountCreationRequest;
import org.example.banksimulator.entity.Account;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/with-deposit")
    public ResponseEntity<Account> createAccountWithInitialDeposit(
            @Valid @RequestBody AccountCreationRequest accountCreationRequest
    ) throws GlobalException {
        return ResponseEntity.ok(accountService.createAccountWithInitialDeposit(accountCreationRequest));
    }

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<AccountBalanceResponse> getAccountBalance(@PathVariable Long accountId) throws GlobalException {
        return ResponseEntity.ok(accountService.getAccountBalance(accountId));
    }
}
