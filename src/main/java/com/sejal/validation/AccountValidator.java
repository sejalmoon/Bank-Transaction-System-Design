package com.sejal.validation;

public class AccountValidator {
	
	public static void validateAccountId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Account ID cannot be empty");
        }
    }

}
