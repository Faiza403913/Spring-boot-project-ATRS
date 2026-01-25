package com.bank.atrs.common.dto;

public class TransactionRequestDTO {

    private String accountNumber;
    private Double amount;

    public TransactionRequestDTO() {}

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
