package com.bank.atrs.riskengine.service.impl;

import org.springframework.stereotype.Component;

import com.bank.atrs.riskengine.rules.RiskRuleEvaluator;

@Component
public class MediumAmountRuleEvaluator implements RiskRuleEvaluator {

    @Override
    public String getRuleType() {
        return "MEDIUM_AMOUNT";
    }

    @Override
    public boolean evaluate(Double amount) {
        return amount > 50000;
    }

    @Override
    public String getAction() {
        return "REVIEW";
    }
}