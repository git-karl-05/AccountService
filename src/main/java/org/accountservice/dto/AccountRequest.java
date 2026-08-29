package org.accountservice.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import org.accountservice.entity.AccountEntity;

import java.math.BigDecimal;

public class AccountRequest {


    @NotNull(message = "accountId cannot be blank")
    private Long accountId;
    private BigDecimal balance;

    public AccountRequest() {
    }

    public AccountRequest(Long accountId, BigDecimal balance) {
        this.accountId = accountId;
        this.balance = balance;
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
