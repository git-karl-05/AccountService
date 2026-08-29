package org.accountservice.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.accountservice.entity.AccountEntity;
import org.accountservice.entity.AccountType;

import java.math.BigDecimal;

public class AccountRequest {

    @NotNull(message = "customerId is required")
    private Long customerId;

    @NotBlank(message = "Account type is required")
    private AccountType accountType;

    @NotNull(message = "Initial balance is required")
    @PositiveOrZero(message = "Initial balance cannot be negative")
    private BigDecimal initialBalance;

    public AccountRequest() {}

    public AccountRequest(Long customerId, AccountType accountType, BigDecimal initialBalance) {
        this.customerId = customerId;
        this.accountType = accountType;
        this.initialBalance = initialBalance;
    }

    public @NotNull(message = "customerId is required") Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(@NotNull(message = "customerId is required") Long customerId) {
        this.customerId = customerId;
    }

    public @NotBlank(message = "Account type is required") AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(@NotBlank(message = "Account type is required") AccountType accountType) {
        this.accountType = accountType;
    }

    public @NotNull(message = "Initial balance is required") BigDecimal getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(@NotNull(message = "Initial balance is required") BigDecimal initialBalance) {
        this.initialBalance = initialBalance;
    }
}
