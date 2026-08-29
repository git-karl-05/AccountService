package org.accountservice.service;

import org.accountservice.dto.AccountRequest;
import org.accountservice.dto.AccountResponse;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {

    AccountResponse createAccount(AccountRequest request);

    AccountResponse getAccountById(Long accountId);

    List<AccountResponse> getAllAccounts();

    AccountResponse debitAccount(Long accountId, BigDecimal amount);

    AccountResponse creditAccount(Long accountId, BigDecimal amount);
}
