package com.sejal.exception;

public class InsufficientFundsException extends RuntimeException {
	
    public InsufficientFundsException(String id) {
        super("Insufficient funds in account: " + id);
    }

}
