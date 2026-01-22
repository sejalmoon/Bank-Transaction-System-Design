package com.sejal.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sejal.exception.AccountNotFoundException;
import com.sejal.exception.DuplicateAccountException;
import com.sejal.exception.InsufficientFundsException;
import com.sejal.model.Account;
import com.sejal.repository.AccountRepository;
import com.sejal.validation.AccountValidator;
import com.sejal.validation.AmountValidator;

@Service
public class AccountServiceImpl implements AccountService{
	
	@Autowired
	private AccountRepository accountRepository;

	@Override
	public void createAccount(String accountId) {
		AccountValidator.validateAccountId(accountId);
		
		if(accountRepository.existsById(accountId)) {
			throw new DuplicateAccountException(accountId);
		}
		
		accountRepository.save(new Account(accountId, BigDecimal.ZERO));
	}

	@Override
	@Transactional
	public void deposit(String accountId, BigDecimal amount) {
		AmountValidator.validate(amount);

        Account account = getLockedAccount(accountId);
        account.credit(amount);
		
	}

	@Override
	@Transactional
	public void withdraw(String accountId, BigDecimal amount) {
		AmountValidator.validate(amount);
		
		Account account = getLockedAccount(accountId);
		if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(accountId);
        }

        account.debit(amount);
		
	}

	@Override
	@Transactional
	public void transfer(String from, String to, BigDecimal amount) {
		AmountValidator.validate(amount);

        Account source = getLockedAccount(from);
        Account target = getLockedAccount(to);
        
        if (source.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(from);
        }
        
        source.debit(amount);
        target.credit(amount);
		
	}

	@Override
	public BigDecimal getBalance(String accountId) {
		return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId))
                .getBalance();
	}
	
	private Account getLockedAccount(String accountId) {
		return accountRepository.findByAccountId(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));
	}

}
