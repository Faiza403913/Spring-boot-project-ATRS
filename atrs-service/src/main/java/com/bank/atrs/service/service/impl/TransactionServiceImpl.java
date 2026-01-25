//package com.bank.atrs.service.service.impl;
//
//import com.bank.atrs.common.dto.TransactionRequestDTO;
//import com.bank.atrs.common.dto.TransactionResponseDTO;
//import com.bank.atrs.common.enums.RiskLevel;
//import com.bank.atrs.common.enums.TransactionStatus;
//import com.bank.atrs.persistence.entity.AuditLogEntity;
//import com.bank.atrs.persistence.entity.RiskScoreEntity;
//import com.bank.atrs.persistence.entity.TransactionEntity;
//import com.bank.atrs.persistence.repository.AuditLogRepository;
//import com.bank.atrs.persistence.repository.RiskScoreRepository;
//import com.bank.atrs.persistence.repository.TransactionRepository;
//import com.bank.atrs.service.mapper.TransactionMapper;
//import com.bank.atrs.service.service.RiskScoringService;
//import com.bank.atrs.service.service.TransactionService;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//
//@Service
//public class TransactionServiceImpl implements TransactionService {
//
//    private final TransactionRepository transactionRepository;
//    private final RiskScoreRepository riskScoreRepository;
//    private final AuditLogRepository auditLogRepository;
//    private final RiskScoringService riskScoringService;
//
//    public TransactionServiceImpl(TransactionRepository transactionRepository,
//                                  RiskScoreRepository riskScoreRepository,
//                                  AuditLogRepository auditLogRepository,
//                                  RiskScoringService riskScoringService) {
//        this.transactionRepository = transactionRepository;
//        this.riskScoreRepository = riskScoreRepository;
//        this.auditLogRepository = auditLogRepository;
//        this.riskScoringService = riskScoringService;
//    }
//
//    @Override
//    public TransactionResponseDTO processTransaction(TransactionRequestDTO request) {
//
//        String accountNumber = request.getAccountNumber();
//
//        // 1️⃣ CALL RISK ENGINE (MICROSERVICE)
//        int riskScore = riskScoringService.calculateRiskScore(request.getAmount());
//
//        RiskLevel riskLevel =
//                riskScore >= 80 ? RiskLevel.HIGH :
//                riskScore >= 40 ? RiskLevel.MEDIUM :
//                                  RiskLevel.LOW;
//
//        // 2️⃣ SAVE TRANSACTION
//        TransactionEntity tx = TransactionMapper.toEntity(request);
//        tx.setRiskScore(riskScore);
//        tx.setStatus(
//                riskScore >= 70
//                        ? TransactionStatus.RISKY.name()
//                        : TransactionStatus.SUCCESS.name()
//        );
//        tx.setTransactionTime(LocalDateTime.now());
//
//        tx = transactionRepository.save(tx);
//
//        // 3️⃣ UPSERT RISK SCORE
//        RiskScoreEntity risk =
//                riskScoreRepository.findByAccountNumber(accountNumber)
//                        .orElseGet(() -> {
//                            RiskScoreEntity r = new RiskScoreEntity();
//                            r.setAccountNumber(accountNumber);
//                            return r;
//                        });
//
//        risk.setScore(riskScore);
//        risk.setRiskLevel(riskLevel.name());
//        risk.setUpdatedAt(LocalDateTime.now());
//        riskScoreRepository.save(risk);
//
//        // 4️⃣ AUDIT LOG
//        AuditLogEntity audit = new AuditLogEntity();
//        audit.setAction("TRANSACTION_PROCESSED");
//        audit.setAccountNumber(accountNumber);
//        audit.setDetails(
//                "Amount=" + request.getAmount() +
//                ", RiskScore=" + riskScore
//        );
//        audit.setCreatedAt(LocalDateTime.now());
//        auditLogRepository.save(audit);
//
//        // 5️⃣ RESPONSE
//        return TransactionMapper.toResponseDTO(tx);
//    }
//}

package com.bank.atrs.service.service.impl;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.bank.atrs.common.dto.TransactionRequestDTO;
import com.bank.atrs.common.dto.TransactionResponseDTO;
import com.bank.atrs.common.enums.RiskLevel;
import com.bank.atrs.common.enums.TransactionStatus;
import com.bank.atrs.persistence.entity.AuditLogEntity;
import com.bank.atrs.persistence.entity.RiskScoreEntity;
import com.bank.atrs.persistence.entity.TransactionEntity;
import com.bank.atrs.persistence.repository.AuditLogRepository;
import com.bank.atrs.persistence.repository.RiskScoreRepository;
import com.bank.atrs.persistence.repository.TransactionRepository;
import com.bank.atrs.service.exception.BusinessException;
import com.bank.atrs.service.exception.ValidationException;
import com.bank.atrs.service.mapper.TransactionMapper;
import com.bank.atrs.service.service.RiskScoringService;
import com.bank.atrs.service.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {

    private static final Logger log =
            LoggerFactory.getLogger(TransactionServiceImpl.class);

    private final TransactionRepository transactionRepository;
    private final RiskScoreRepository riskScoreRepository;
    private final AuditLogRepository auditLogRepository;
    private final RiskScoringService riskScoringService;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  RiskScoreRepository riskScoreRepository,
                                  AuditLogRepository auditLogRepository,
                                  RiskScoringService riskScoringService) {
        this.transactionRepository = transactionRepository;
        this.riskScoreRepository = riskScoreRepository;
        this.auditLogRepository = auditLogRepository;
        this.riskScoringService = riskScoringService;
    }

    @Override
    public TransactionResponseDTO processTransaction(TransactionRequestDTO request) {

        // 🔹 Defensive checks (service-level safety)
        if (request == null) {
            throw new ValidationException("Transaction request cannot be null");
        }

        // 🔹 Calculate risk score
        int riskScore = riskScoringService.calculateRiskScore(request.getAmount());
        log.info("Calculated risk score={} for account={}",
                riskScore, request.getAccountNumber());

        // 🔹 Business rule: block very risky transactions
        if (riskScore >= 90) {
            throw new BusinessException(
                    "Transaction blocked due to extremely high risk"
            );
        }

        // 🔹 Determine risk level
        RiskLevel riskLevel =
                riskScore >= 80 ? RiskLevel.HIGH :
                riskScore >= 40 ? RiskLevel.MEDIUM :
                                  RiskLevel.LOW;

        // 🔹 Save transaction
        TransactionEntity tx = TransactionMapper.toEntity(request);
        tx.setRiskScore(riskScore);
        tx.setStatus(
                riskScore >= 70
                        ? TransactionStatus.RISKY.name()
                        : TransactionStatus.SUCCESS.name()
        );
        tx.setTransactionTime(LocalDateTime.now());

        tx = transactionRepository.save(tx);

        // 🔹 UPSERT risk score per account
        RiskScoreEntity riskScoreEntity =
                riskScoreRepository
                        .findByAccountNumber(request.getAccountNumber())
                        .orElseGet(() -> {
                            RiskScoreEntity r = new RiskScoreEntity();
                            r.setAccountNumber(request.getAccountNumber());
                            return r;
                        });

        riskScoreEntity.setScore(riskScore);
        riskScoreEntity.setRiskLevel(riskLevel.name());
        riskScoreEntity.setUpdatedAt(LocalDateTime.now());

        riskScoreRepository.save(riskScoreEntity);

        // 🔹 Audit logging
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
         String performedBy = (auth != null && auth.isAuthenticated())? auth.getName() : "SYSTEM";
        AuditLogEntity audit = new AuditLogEntity();
        audit.setAction("TRANSACTION_PROCESSED");
        
		audit.setPerformedBy(request.getAccountNumber());
		audit.setTimestamp(LocalDateTime.now());
        audit.setAccountNumber(request.getAccountNumber());
        audit.setDetails(
                "Amount=" + request.getAmount() +
                ", RiskScore=" + riskScore +
                ", RiskLevel=" + riskLevel
        );
        
         
        auditLogRepository.save(audit);

        log.info("Transaction completed successfully for account={}",
                request.getAccountNumber());

        return TransactionMapper.toResponseDTO(tx);
    }
}