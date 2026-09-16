package org.accountservice.service;


import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.accountservice.dto.AccountRequest;
import org.accountservice.dto.AccountResponse;
import org.accountservice.dto.AccountTransactionRequest;
import org.accountservice.entity.AccountEntity;
import org.accountservice.entity.AccountStatus;
import org.accountservice.entity.AccountType;
import org.accountservice.entity.ProcessedOperationEntity;
import org.accountservice.exception.AccountNotActiveException;
import org.accountservice.exception.AccountNotFoundException;
import org.accountservice.exception.InsufficientFundsException;
import org.accountservice.exception.InvalidTransactionAmountException;
import org.accountservice.repository.AccountRepository;
import org.accountservice.repository.ProcessedOperationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService{

    private static final Logger log = LoggerFactory.getLogger(AccountServiceImpl.class);
    private final AccountRepository accountRepository;
    private final ProcessedOperationRepository processedOperationRepository;

    public AccountServiceImpl(AccountRepository accountRepository, ProcessedOperationRepository processedOperationRepository){
        this.accountRepository = accountRepository;
        this.processedOperationRepository = processedOperationRepository;
    }

    @Override
    public AccountResponse createAccount(AccountRequest request) {
        AccountEntity account = new AccountEntity();

        account.setCustomerId(request.getCustomerId());
        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getInitialBalance());
        account.setAccountStatus(AccountStatus.ACTIVE);
        account.setCreatedAt(LocalDateTime.now());
        account.setLastUpdated(LocalDateTime.now());

        return new AccountResponse(accountRepository.save(account));
    }

    @Override
    public AccountResponse getAccountById(Long accountId) throws Exception {

        AccountEntity existingAccount = getAccountEntityById(accountId);

        return new AccountResponse(existingAccount);
    }

    @Override
    public List<AccountResponse> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::new)
                .toList();
    }

    @Transactional
    @Override
    public AccountResponse debitAccount(Long accountId, AccountTransactionRequest request) {

        if (processedOperationRepository.existsByOperationId(request.getOperationId())) {
            return new AccountResponse(getAccountEntityById(accountId));
        }

        log.info("Beginning debit process for account ID: {} for amount: {}", accountId, amount);
        AccountEntity account = getAccountEntityById(accountId);

        validateAccount(account, request.getAmount());

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientFundsException();
        }

        BigDecimal newBalance = account.getBalance().subtract(amount);
        log.info("Saving account ID: {} with updated balance: {}", accountId, newBalance);
        account.setBalance(newBalance);

        accountRepository.save(account);

        ProcessedOperationEntity operation = new ProcessedOperationEntity();

        operation.setOperationId(request.getOperationId());
        operation.setAccountId(accountId);
        operation.setAmount(request.getAmount());
        operation.setOperationType("DEBIT");

        processedOperationRepository.save(operation);

        return new AccountResponse(account);
    }

    @Transactional
    @Override
    public AccountResponse creditAccount(Long accountId, AccountTransactionRequest request) {

        if (processedOperationRepository.existsByOperationId(request.getOperationId())) {
            return new AccountResponse(getAccountEntityById(accountId));
        }

        log.info("Beginning credit process for account ID: {} for amount: {}", accountId, amount);
        AccountEntity account = getAccountEntityById(accountId);

        validateAccount(account, request.getAmount());

        BigDecimal newBalance = account.getBalance().add(amount);
        log.info("Saving account ID: {} with updated balance: {}", accountId, newBalance);
        account.setBalance(newBalance);

        accountRepository.save(account);

        ProcessedOperationEntity operation = new ProcessedOperationEntity();

        operation.setOperationId(request.getOperationId());
        operation.setAccountId(accountId);
        operation.setAmount(request.getAmount());
        operation.setOperationType("CREDIT");

        processedOperationRepository.save(operation);

        return new AccountResponse(account);
    }

    private String generateAccountNumber() {
        long number = 1_000_000_000L +
                (long) (Math.random() * 9_000_000_000L);

        return String.valueOf(number);
    }

    private void validateAccount(AccountEntity account, BigDecimal amount) {

        if (!AccountStatus.ACTIVE.equals(account.getAccountStatus())) {
            throw new AccountNotActiveException(account.getAccountId());
        }

        if (amount == null || (amount.compareTo(BigDecimal.ZERO) <= 0)) {
            throw new InvalidTransactionAmountException(amount);
        }
    }

    private AccountEntity getAccountEntityById(Long accountId) {

        return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));
    }

    private ProcessedOperationEntity getProcessedOperationById(Long operationId) {
        return processedOperationRepository.findById(operationId)
                .orElseThrow(() -> new RuntimeException("Processed operation not found"));
    }
}
