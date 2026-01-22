package com.sejal;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.sejal.service.AccountService;

@Component
@Profile("!test") 
public class StartupRunner implements CommandLineRunner {

    private final AccountService accountService;

    public StartupRunner(AccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public void run(String... args) {
        accountService.createAccount("A1");
        accountService.createAccount("A2");

        accountService.deposit("A1", BigDecimal.valueOf(1000));
        accountService.transfer("A1", "A2", BigDecimal.valueOf(300));

        System.out.println("A1 Balance: " + accountService.getBalance("A1"));
        System.out.println("A2 Balance: " + accountService.getBalance("A2"));
    }
}
