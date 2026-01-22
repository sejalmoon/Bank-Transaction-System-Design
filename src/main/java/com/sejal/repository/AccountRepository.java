package com.sejal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.sejal.model.Account;

import jakarta.persistence.LockModeType;

public interface AccountRepository extends JpaRepository<Account , String>{
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Account> findByAccountId(String accountId);

}
