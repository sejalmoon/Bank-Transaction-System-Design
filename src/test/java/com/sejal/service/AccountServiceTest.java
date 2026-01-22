package com.sejal.service;

import com.sejal.exception.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional  
class AccountServiceTest {

    @Autowired
    private AccountService accountService;

    @BeforeEach
    void setup() {
        accountService.createAccount("A1");
        accountService.createAccount("A2");
    }

    @Test
    void deposit_shouldIncreaseBalance() {
        accountService.deposit("A1", BigDecimal.valueOf(500));
        assertEquals(BigDecimal.valueOf(500), accountService.getBalance("A1"));
    }

    @Test
    void withdraw_shouldDecreaseBalance() {
        accountService.deposit("A1", BigDecimal.valueOf(500));
        accountService.withdraw("A1", BigDecimal.valueOf(200));
        assertEquals(BigDecimal.valueOf(300), accountService.getBalance("A1"));
    }

    @Test
    void transfer_shouldMoveMoneyAtomically() {
        accountService.deposit("A1", BigDecimal.valueOf(1000));
        accountService.transfer("A1", "A2", BigDecimal.valueOf(300));

        assertEquals(BigDecimal.valueOf(700), accountService.getBalance("A1"));
        assertEquals(BigDecimal.valueOf(300), accountService.getBalance("A2"));
    }

    @Test
    void duplicateAccount_shouldFail() {
        assertThrows(DuplicateAccountException.class,
                () -> accountService.createAccount("A1"));
    }

    @Test
    void withdrawWithInsufficientFunds_shouldFail() {
        assertThrows(InsufficientFundsException.class,
                () -> accountService.withdraw("A1", BigDecimal.valueOf(100)));
    }

    @Test
    void transferWithInsufficientFunds_shouldFailAndRollback() {
        accountService.deposit("A1", BigDecimal.valueOf(100));

        assertThrows(InsufficientFundsException.class,
                () -> accountService.transfer("A1", "A2", BigDecimal.valueOf(300)));

        assertEquals(BigDecimal.valueOf(100), accountService.getBalance("A1"));
        assertEquals(BigDecimal.ZERO, accountService.getBalance("A2"));
    }

    @Test
    void transferToNonExistingAccount_shouldFail() {
        accountService.deposit("A1", BigDecimal.valueOf(100));

        assertThrows(AccountNotFoundException.class,
                () -> accountService.transfer("A1", "A3", BigDecimal.valueOf(50)));
    }
}
