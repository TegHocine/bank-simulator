package org.example.banksimulator.controller;

import jakarta.validation.Valid;
import org.example.banksimulator.dto.TransactionResponse;
import org.example.banksimulator.dto.TransferRequest;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<List<TransactionResponse>> getTransactionByAccountId(@PathVariable Long accountId) {
        return ResponseEntity.ok(transactionService.getTransactionByAccountId(accountId));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?>  transferFunds(@Valid @RequestBody TransferRequest transferRequest) throws GlobalException {
        transactionService.transferFunds(transferRequest);
        return ResponseEntity.ok("Transfer successful");
    }
}
