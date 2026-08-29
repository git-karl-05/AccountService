package org.accountservice.controller;


import org.accountservice.dto.AccountResponse;
import org.accountservice.service.AccountService;
import org.accountservice.service.AccountServiceImpl;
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
    public ResponseEntity<AccountResponse> getAccountById(Long id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @PostMapping("/{accountId}/debit")
    public void debitAccount(@PathVariable Long accountId, @RequestBody BigDecimal amount) {
        accountService.debitAccount(accountId, amount);
    }

    @PostMapping("/{accountId}/credit")
    public void creditAccount(@PathVariable Long accountId, @RequestBody BigDecimal amount) {
        accountService.creditAccount(accountId, amount);
    }

}
