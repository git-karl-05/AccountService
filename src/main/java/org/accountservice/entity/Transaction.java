package org.accountservice.entity;

import java.math.BigDecimal;

public class Transaction {

    private Long transactionId;
    private Long accountId;
    private BigDecimal amount;
    private TransactionType type;

    public Transaction(
            Long transactionId,
            Long accountId,
            BigDecimal amount,
            TransactionType type) {

        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }
}
