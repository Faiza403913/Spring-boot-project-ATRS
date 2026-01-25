//package com.bank.atrs.riskengine.service.impl;
//
//import com.bank.atrs.common.enums.RiskLevel;
//import com.bank.atrs.riskengine.service.RiskCalculationService;
//import org.springframework.stereotype.Service;
//
//@Service
//public class RiskCalculationServiceImpl implements RiskCalculationService {
//
//    @Override
//    public int calculateRiskScore(Double amount) {
//
//        if (amount == null) {
//            return 0;
//        }
//
//        if (amount >= 100000) {
//            return 90;
//        } else if (amount >= 50000) {
//            return 60;
//        } else if (amount >= 10000) {
//            return 30;
//        } else {
//            return 10;
//        }
//    }
//
//    @Override
//    public String calculateRiskLevel(int score) {
//
//        if (score >= 80) {
//            return RiskLevel.HIGH.name();
//        } else if (score >= 40) {
//            return RiskLevel.MEDIUM.name();
//        } else {
//            return RiskLevel.LOW.name();
//        }
//    }
//}

package com.bank.atrs.riskengine.service.impl;

import com.bank.atrs.riskengine.service.RiskCalculationService;
import org.springframework.stereotype.Service;

@Service
public class RiskCalculationServiceImpl implements RiskCalculationService {

    @Override
    public int calculateRiskScore(Double amount) {

        if (amount == null || amount <= 0) return 0;

        if (amount >= 100000) return 90;
        if (amount >= 50000)  return 60;
        if (amount >= 10000)  return 30;
        return 10;
    }
}

