package org.accountservice.exception;

import java.math.BigDecimal;

public class InvalidTransactionAmountException extends RuntimeException{
    public InvalidTransactionAmountException(BigDecimal amount) {
        super("Invalid transaction amount: " + amount);
    }
}
