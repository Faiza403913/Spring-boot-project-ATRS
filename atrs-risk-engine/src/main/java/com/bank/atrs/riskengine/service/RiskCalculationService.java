package com.bank.atrs.riskengine.service;

public interface RiskCalculationService {

    int calculateRiskScore(Double amount);

    //String calculateRiskLevel(int score);
}
