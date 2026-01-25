package com.bank.atrs.api.controller;

import com.bank.atrs.common.dto.ApiResponseDTO;
import com.bank.atrs.service.service.RiskScoringService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
public class RiskController {

    private final RiskScoringService riskScoringService;

    public RiskController(RiskScoringService riskScoringService) {
        this.riskScoringService = riskScoringService;
    }

    /**
     * Calculate risk score only (NO DB update)
     */
    @GetMapping("/calculate")
    public ApiResponseDTO<Integer> calculateRisk(@RequestParam Double amount) {
        int score = riskScoringService.calculateRiskScore(amount);
        return new ApiResponseDTO<>(true, "Risk calculated", score);
    }

    /**
     * Fetch stored risk score from DB
     */
    @GetMapping("/{accountNumber}")
    public ApiResponseDTO<Integer> getAccountRisk(@PathVariable String accountNumber) {
        int score = riskScoringService.getRiskScoreForAccount(accountNumber);
        return new ApiResponseDTO<>(true, "Risk fetched", score);
    }
}