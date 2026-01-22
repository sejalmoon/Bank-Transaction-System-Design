package com.sejal.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Account {
	
	@Id
	private String accountId;
	
	@Column(nullable = false)
	private BigDecimal balance;
	
	protected Account() {}
	
	public Account(String accountId, BigDecimal balance) {
		this.accountId = accountId;
		this.balance = balance;		
	}
	
	public String getAccountId() {
        return accountId;
    }

    public BigDecimal getBalance() {
        return balance;
    }
    
    public void credit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void debit(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }

}
