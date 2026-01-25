package com.bank.atrs.persistence.repository;

import com.bank.atrs.persistence.entity.RiskScoreEntity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskScoreRepository extends JpaRepository<RiskScoreEntity, Long> {

	Optional<RiskScoreEntity> findByAccountNumber(String accountNumber);
}
