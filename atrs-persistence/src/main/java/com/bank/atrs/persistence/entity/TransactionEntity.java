package com.bank.atrs.persistence.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNumber;
    private Double amount;
    private Integer riskScore;
    private String status;
    private LocalDateTime transactionTime;

    public Long getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public Double getAmount() { return amount; }
    public Integer getRiskScore() { return riskScore; }
    public String getStatus() { return status; }
    public LocalDateTime getTransactionTime() { return transactionTime; }

    public void setId(Long id) { this.id = id; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public void setAmount(Double amount) { this.amount = amount; }
    public void setRiskScore(Integer riskScore) { this.riskScore = riskScore; }
    public void setStatus(String status) { this.status = status; }
    public void setTransactionTime(LocalDateTime transactionTime) { this.transactionTime = transactionTime; }
}
