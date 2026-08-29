package org.accountservice.exception;

import java.math.BigDecimal;

public class InvalidTransactionAmount extends RuntimeException{
    public InvalidTransactionAmount(BigDecimal amount) {
        super("Invalid transaction amount: " + amount);
    }
}
