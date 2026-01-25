package com.bank.atrs.riskengine.service.impl;

import org.springframework.stereotype.Component;

import com.bank.atrs.riskengine.rules.RiskRuleEvaluator;

@Component
public class HighAmountRuleEvaluator implements RiskRuleEvaluator {

    @Override
    public String getRuleType() {
        return "HIGH_AMOUNT";
    }

    @Override
    public boolean evaluate(Double amount) {
        return amount > 100000;
    }

    @Override
    public String getAction() {
        return "BLOCK";
    }
}