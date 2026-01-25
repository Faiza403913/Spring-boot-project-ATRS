package com.bank.atrs.riskengine.rules;

import com.bank.atrs.common.dto.TransactionRequestDTO;
import com.bank.atrs.persistence.entity.RiskRuleEntity;

public interface RiskRuleEvaluator {

    String getRuleType();

    boolean evaluate(Double amount);

    String getAction(); // ALLOW / BLOCK / REVIEW
}
