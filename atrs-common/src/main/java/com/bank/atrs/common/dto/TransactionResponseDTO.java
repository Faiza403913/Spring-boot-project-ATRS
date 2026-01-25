package com.bank.atrs.common.dto;

public class TransactionResponseDTO {

    private Long transactionId;
    private String status;
    private Integer riskScore;

    
public TransactionResponseDTO() {}
	

	public TransactionResponseDTO(Long transactionId, String status, Integer riskScore) {
		
		this.transactionId = transactionId;
		this.status = status;
		this.riskScore = riskScore;
	}

	public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(Integer riskScore) {
        this.riskScore = riskScore;
    }
}
