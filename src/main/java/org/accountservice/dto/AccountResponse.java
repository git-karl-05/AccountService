package org.accountservice.dto;

import jakarta.persistence.Column;
import org.accountservice.entity.AccountEntity;

import java.math.BigDecimal;

public class AccountResponse {

    private Long id;
    private Long accountId;
    private BigDecimal balance;

    public AccountResponse(AccountEntity entity) {
        this.id = entity.getId();
        this.accountId = entity.getAccountId();
        this.balance = entity.getBalance();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
