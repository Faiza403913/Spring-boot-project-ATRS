//package com.bank.atrs.riskengine.controller;
//
//import com.bank.atrs.common.dto.ApiResponseDTO;
//import com.bank.atrs.common.dto.RiskScoreDTO;
//import com.bank.atrs.riskengine.service.RiskCalculationService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/risk-engine")
//public class RiskCalculationController {
//
//    private final RiskCalculationService riskCalculationService;
//
//    public RiskCalculationController(RiskCalculationService riskCalculationService) {
//        this.riskCalculationService = riskCalculationService;
//    }
//
//    @GetMapping("/calculate")
//    public ApiResponseDTO<RiskScoreDTO> calculateRisk(
//            @RequestParam Double amount) {
//
//        int score = riskCalculationService.calculateRiskScore(amount);
//        String level = riskCalculationService.calculateRiskLevel(score);
//
//        RiskScoreDTO dto = new RiskScoreDTO();
//        dto.setScore(score);
//        dto.setLevel(level);
//
//        return new ApiResponseDTO<>(true, "Risk calculated", dto);
//    }
//}

package com.bank.atrs.riskengine.controller;

import com.bank.atrs.common.dto.ApiResponseDTO;
import com.bank.atrs.riskengine.service.RiskCalculationService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk-engine")
public class RiskCalculationController {

    private final RiskCalculationService service;

    public RiskCalculationController(RiskCalculationService service) {
        this.service = service;
    }

    @GetMapping("/calculate")
    public ApiResponseDTO<Integer> calculate(@RequestParam Double amount) {
        int score = service.calculateRiskScore(amount);
        return new ApiResponseDTO<>(true, "Risk calculated", score);
    }
}

