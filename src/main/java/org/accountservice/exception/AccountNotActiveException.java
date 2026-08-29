package org.accountservice.exception;

public class AccountNotActiveException extends RuntimeException{
    public AccountNotActiveException(Long accountId) {
        super("Account ID: " + accountId + " is not currently active");
    }
}
