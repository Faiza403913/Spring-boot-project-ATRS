package com.bank.atrs.service.service;

public interface AuditService {

    void logAction(String action, String performedBy);

	void log(String action, String details);
}
