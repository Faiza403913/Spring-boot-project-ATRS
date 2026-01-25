package com.bank.atrs.common.util;

import java.util.Random;

public class RiskCalculationUtil {

    public static int calculateRisk(Double amount) {
        int base = new Random().nextInt(30);
        if (amount > 100000) {
            base += 50;
        }
        return Math.min(base, 100);
    }
}
