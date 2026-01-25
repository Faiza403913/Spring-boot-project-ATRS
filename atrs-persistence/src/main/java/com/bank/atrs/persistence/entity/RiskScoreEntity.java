package com.bank.atrs.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "risk_scores")
public class RiskScoreEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer score;

    private String riskLevel;

    @OneToOne
    @JoinColumn(name = "transaction_id")
    private TransactionEntity transaction;
    @Column(name = "account_number", unique=true, nullable = false)
    private String accountNumber;

    

	public Long getId() {
        return id;
    }

    public Integer getScore() {
        return score;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public TransactionEntity getTransaction() {
        return transaction;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public void setTransaction(TransactionEntity transaction) {
        this.transaction = transaction;
    }

	public void setAccountNumber(String accountNumber) {
		// TODO Auto-generated method stub
		this.accountNumber= accountNumber;
	}

	public void setUpdatedAt(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}
}
