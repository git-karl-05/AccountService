package org.accountservice.exception;

import org.accountservice.dto.AccountResponse;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(Long accountId) {
        super("Account with ID: " + accountId + " not found");
    }
}
