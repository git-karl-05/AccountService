package org.accountservice;

import org.accountservice.dto.AccountRequest;
import org.accountservice.dto.AccountResponse;
import org.accountservice.dto.AccountTransactionRequest;
import org.accountservice.entity.AccountEntity;
import org.accountservice.entity.AccountStatus;
import org.accountservice.entity.AccountType;
import org.accountservice.repository.AccountRepository;
import org.accountservice.service.AccountServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountServiceImpl accountServiceImpl;

    private AccountRequest createAccountRequest() {

        AccountRequest request = new AccountRequest();
        request.setCustomerId(1L);
        request.setAccountType(AccountType.CHECKINGS);
        request.setInitialBalance(BigDecimal.valueOf(100.00));

        return request;
    }

    private AccountEntity createAccountEntity() {

        AccountEntity account = new AccountEntity();

        account.setAccountId(1L);
        account.setCustomerId(100L);
        account.setAccountType(AccountType.CHECKINGS);
        account.setBalance(BigDecimal.valueOf(100.00));
        account.setAccountStatus(AccountStatus.ACTIVE);

        return account;
    }

    @Test
    public void debitAccount_shouldDecreaseBalance() throws Exception {

        AccountEntity account = createAccountEntity();

        AccountTransactionRequest request = new AccountTransactionRequest();
        request.setAmount(BigDecimal.valueOf(25));


        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(any(AccountEntity.class)))
                .thenReturn(account);

        AccountResponse result = accountServiceImpl.debitAccount(1L, request);

        assertEquals(0, result.getBalance().compareTo(BigDecimal.valueOf(75)));

        verify(accountRepository).findById(1L);
        verify(accountRepository).save(account);
    }

    @Test
    public void creditAccount_shouldIncreaseBalance() {

        AccountEntity account = createAccountEntity();

        BigDecimal creditAmount = BigDecimal.valueOf(25);

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));

        when(accountRepository.save(any(AccountEntity.class)))
                .thenReturn(account);


    }
}
