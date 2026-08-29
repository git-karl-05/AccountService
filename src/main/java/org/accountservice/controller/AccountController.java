package org.accountservice.controller;


import jakarta.validation.Valid;
import org.accountservice.dto.AccountResponse;
import org.accountservice.service.AccountService;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccountByAccountId(@Valid @PathVariable Long accountId) {
        AccountResponse response = accountService.getAccountByAccountId(accountId);
        return ResponseEntity.ok(response);
    }
}
