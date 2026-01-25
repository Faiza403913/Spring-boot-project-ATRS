package com.bank.atrs.service.service;

public interface RiskScoringService {

    int calculateRiskScore(Double amount);

	int getRiskScoreForAccount(String accountNumber);

	
}
