package com.bank.atrs.service.service;

import com.bank.atrs.common.dto.TransactionRequestDTO;
import com.bank.atrs.common.dto.TransactionResponseDTO;

public interface TransactionService {

    TransactionResponseDTO processTransaction(TransactionRequestDTO requestDTO);
}
