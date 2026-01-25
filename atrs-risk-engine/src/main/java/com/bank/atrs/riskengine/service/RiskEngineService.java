package com.bank.atrs.riskengine.service;

import org.springframework.stereotype.Service;

import com.bank.atrs.riskengine.rules.RiskRuleEvaluator;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RiskEngineService {

    private final Map<String, RiskRuleEvaluator> evaluators;

    public RiskEngineService(List<RiskRuleEvaluator> evaluatorList) {

        // CLEAN, SAFE, INTERVIEW-READY
        this.evaluators = evaluatorList.stream()
                .collect(Collectors.toMap(
                        RiskRuleEvaluator::getRuleType,
                        e -> e
                ));
    }

    public String evaluate(Double amount) {

        for (RiskRuleEvaluator rule : evaluators.values()) {

            if (rule.evaluate(amount)) {
                return rule.getAction(); // BLOCK / REVIEW
            }
        }

        return "ALLOW";
    }
}

