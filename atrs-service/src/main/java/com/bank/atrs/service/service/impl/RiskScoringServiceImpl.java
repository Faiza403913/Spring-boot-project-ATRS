//package com.bank.atrs.service.service.impl;
//
//import com.bank.atrs.common.dto.ApiResponseDTO;
//import com.bank.atrs.service.service.RiskScoringService;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Map;
//
//@Service
//public class RiskScoringServiceImpl implements RiskScoringService {
//
//    private final RestTemplate restTemplate;
//
//    public RiskScoringServiceImpl(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    @Override
//    public int calculateRiskScore(Double amount) {
//
//        String url =
//            "http://localhost:9091/api/risk-engine/calculate?amount=" + amount;
//
//        ApiResponseDTO<?> response =
//                restTemplate.getForObject(url, ApiResponseDTO.class);
//
//        if (response == null || response.getData() == null) return 0;
//        @SuppressWarnings("unchecked")
//        Map<String, Object> map= (Map<String, Object>)
//        		response.getData();
//        
//        Object scoreObj = map.get("score");
//        return scoreObj == null ? 0 : ((Number) scoreObj).intValue();
//    }
//
//	@Override
//	public int getRiskScoreForAccount(String accountNumber) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//
//	
//}

package com.bank.atrs.service.service.impl;

import com.bank.atrs.common.dto.ApiResponseDTO;
import com.bank.atrs.service.service.RiskScoringService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RiskScoringServiceImpl implements RiskScoringService {

    private final RestTemplate restTemplate;

    public RiskScoringServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public int calculateRiskScore(Double amount) {

        String url =
            "http://localhost:9091/api/risk-engine/calculate?amount=" + amount;

        ApiResponseDTO<?> response =
                restTemplate.getForObject(url, ApiResponseDTO.class);

        return response == null || response.getData() == null
                ? 0
                : ((Number) response.getData()).intValue();
    }

	@Override
	public int getRiskScoreForAccount(String accountNumber) {
		// TODO Auto-generated method stub
		return 0;
	}
}

