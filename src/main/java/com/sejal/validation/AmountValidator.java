package com.sejal.validation;

import java.math.BigDecimal;

public class AmountValidator {
	
	public static void validate(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be > 0");
        }
    }

}
