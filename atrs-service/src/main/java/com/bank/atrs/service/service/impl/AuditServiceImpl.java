package com.bank.atrs.service.service.impl;

import com.bank.atrs.persistence.entity.AuditLogEntity;
import com.bank.atrs.persistence.repository.AuditLogRepository;
import com.bank.atrs.service.service.AuditService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository repository;

    public AuditServiceImpl(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void log(String action, String details) {
        AuditLogEntity log = new AuditLogEntity();
        log.setAction(action);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        repository.save(log);
    }

	@Override
	public void logAction(String action, String performedBy) {
		// TODO Auto-generated method stub
		
	}
}
