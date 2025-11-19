package org.example.banksimulator.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.example.banksimulator.dto.TransactionResponse;
import org.example.banksimulator.dto.TransferRequest;
import org.example.banksimulator.entity.Account;
import org.example.banksimulator.entity.Transaction;
import org.example.banksimulator.enums.TransactionType;
import org.example.banksimulator.globalExceptionHandler.GlobalException;
import org.example.banksimulator.repository.AccountRepository;
import org.example.banksimulator.repository.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    public void createDeposit(Account account, BigDecimal amount, String description) {
        log.info("Initial deposit transaction created for accountId={} amount={}", account.getId(), amount);
        Transaction transaction = Transaction.builder()
                .account(account)
                .amount(amount)
                .type(TransactionType.DEPOSIT)
                .description(description)
                .build();
        transactionRepository.save(transaction);
    }

    public List<TransactionResponse> getTransactionByAccountId(Long accountId) {
        List<Transaction> transactions = transactionRepository.findByAccountId(accountId);
        log.info("Fetched {} transactions for accountId={}", transactions.size(), accountId);
        return transactions.stream()
                .map(
                        transaction -> TransactionResponse
                                .builder()
                                .id(transaction.getId())
                                .amount(transaction.getAmount())
                                .description(transaction.getDescription())
                                .type(transaction.getType())
                                .build())
                .toList();
    }

    public BigDecimal getAccountBalance(Long accountId) {
        BigDecimal deposits = transactionRepository
                .sumAmountByAccountIdAndType(accountId, TransactionType.DEPOSIT);
        BigDecimal withdrawals = transactionRepository
                .sumAmountByAccountIdAndType(accountId, TransactionType.WITHDRAWAL);
        log.info("Calculated balance for accountId={} | deposits={} | withdrawals={}",
                accountId, deposits, withdrawals);
        return deposits.subtract(withdrawals);
    }

    @Transactional
    public void transferFunds(TransferRequest transferRequest) throws GlobalException {
        Account fromAccount = getAccountById(transferRequest.getFromAccountId());
        Account toAccount = getAccountById(transferRequest.getToAccountId());

        BigDecimal fromAccountBalance = getAccountBalance(transferRequest.getFromAccountId());

        if (fromAccountBalance.compareTo(transferRequest.getAmount()) < 0) {
            log.warn("Transfer failed: insufficient funds | fromAccountId={} | balance={} | requestedAmount={}",
                    transferRequest.getFromAccountId(), fromAccountBalance, transferRequest.getAmount());
            throw new GlobalException(HttpStatus.BAD_REQUEST, "Insufficient funds");
        }

        Transaction withdrawal = Transaction.builder()
                .account(fromAccount)
                .amount(transferRequest.getAmount())
                .type(TransactionType.WITHDRAWAL)
                .description(transferRequest.getDescription())
                .build();

        Transaction credit = Transaction.builder()
                .account(toAccount)
                .amount(transferRequest.getAmount())
                .type(TransactionType.DEPOSIT)
                .description(transferRequest.getDescription())
                .build();

        transactionRepository.saveAll(List.of(withdrawal, credit));

        log.info("Funds transferred successfully | fromAccountId={} | toAccountId={} | amount={}",
                transferRequest.getFromAccountId(), transferRequest.getToAccountId(), transferRequest.getAmount());
    }

    private Account getAccountById(Long accountId) throws GlobalException {
        return accountRepository.findById(accountId).orElseThrow(
                () -> new GlobalException(HttpStatus.NOT_FOUND, "No account found with ID: " + accountId)
        );
    }
}
