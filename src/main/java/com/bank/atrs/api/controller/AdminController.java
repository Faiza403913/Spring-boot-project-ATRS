package com.bank.atrs.api.controller;

import com.bank.atrs.common.dto.ApiResponseDTO;
import com.bank.atrs.persistence.entity.AuditLogEntity;
import com.bank.atrs.persistence.entity.RiskRuleEntity;
import com.bank.atrs.persistence.repository.AuditLogRepository;
import com.bank.atrs.persistence.repository.RiskRuleRepository;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final RiskRuleRepository ruleRepository;
    private final AuditLogRepository auditLogRepository;

    public AdminController(RiskRuleRepository ruleRepository,
                           AuditLogRepository auditLogRepository) {
        this.ruleRepository = ruleRepository;
        this.auditLogRepository = auditLogRepository;
    }

    // 🔒 ADMIN ONLY
    @PostMapping("/rules")
    public ApiResponseDTO<?> createRule(@RequestBody RiskRuleEntity rule) {
        return new ApiResponseDTO<>(true, "Rule saved",
                ruleRepository.save(rule));
    }

    @GetMapping("/audits")
   public List<AuditLogEntity> getAudits(){
              return  auditLogRepository.findAll();
    }
}
