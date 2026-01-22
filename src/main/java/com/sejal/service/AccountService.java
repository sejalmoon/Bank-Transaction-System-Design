package com.sejal.service;

import java.math.BigDecimal;

public interface AccountService {
	
	void createAccount(String accountId);

    void deposit(String accountId, BigDecimal amount);

    void withdraw(String accountId, BigDecimal amount);

    void transfer(String from, String to, BigDecimal amount);

    BigDecimal getBalance(String accountId);

}
