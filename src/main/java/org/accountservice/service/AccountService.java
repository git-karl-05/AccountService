package org.accountservice.service;

import org.accountservice.dto.AccountRequest;
import org.accountservice.dto.AccountResponse;
import org.accountservice.dto.AccountTransactionRequest;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {

    AccountResponse createAccount(AccountRequest request);

    AccountResponse getAccountById(Long accountId) throws Exception;

    List<AccountResponse> getAllAccounts();

    AccountResponse debitAccount(Long accountId, AccountTransactionRequest request);

    AccountResponse creditAccount(Long accountId, AccountTransactionRequest request);
}
