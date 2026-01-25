package com.bank.atrs.service.mapper;

import com.bank.atrs.common.dto.TransactionRequestDTO;
import com.bank.atrs.common.dto.TransactionResponseDTO;
import com.bank.atrs.persistence.entity.TransactionEntity;

public class TransactionMapper {

    private TransactionMapper() {}

    public static TransactionEntity toEntity(TransactionRequestDTO dto) {
        TransactionEntity entity = new TransactionEntity();
        entity.setAccountNumber(dto.getAccountNumber());
        entity.setAmount(dto.getAmount());
        return entity;
    }

    public static TransactionResponseDTO toResponseDTO(TransactionEntity entity) {
        return new TransactionResponseDTO (
        entity.getId(),
        entity.getStatus(),
       entity.getRiskScore());
      
    }
}
