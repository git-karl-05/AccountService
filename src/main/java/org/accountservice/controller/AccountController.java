package org.accountservice.controller;


import org.accountservice.dto.AccountRequest;
import org.accountservice.dto.AccountResponse;
import org.accountservice.dto.AccountTransactionRequest;
import org.accountservice.service.AccountService;
import org.accountservice.service.AccountServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long accountId) throws Exception {
        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }

    @PostMapping("/{accountId}/debit")
    public ResponseEntity<AccountResponse> debitAccount(@PathVariable Long accountId, @RequestBody AccountTransactionRequest request) {
        return ResponseEntity.ok(accountService.debitAccount(accountId, request));
    }

    @PostMapping("/{accountId}/credit")
    public ResponseEntity<AccountResponse> creditAccount(@PathVariable Long accountId, @RequestBody AccountTransactionRequest request) {
        return ResponseEntity.ok(accountService.creditAccount(accountId, request));
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody AccountRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
    }

}
