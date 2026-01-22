package com.sejal.exception;

public class DuplicateAccountException extends RuntimeException {
	
    public DuplicateAccountException(String id) {
        super("Account already exists: " + id);
    }

}
