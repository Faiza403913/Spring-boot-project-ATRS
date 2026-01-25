package com.bank.atrs.persistence.repository;

import com.bank.atrs.persistence.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

	Object findByAccountNumber(String accountNumber);
}
