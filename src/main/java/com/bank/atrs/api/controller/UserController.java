package com.bank.atrs.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.atrs.common.dto.ApiResponseDTO;
import com.bank.atrs.persistence.repository.TransactionRepository;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final TransactionRepository transactionRepository;

    public UserController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/transactions/{accountNumber}")
    public ApiResponseDTO<?> getMyTransactions(
            @PathVariable String accountNumber) {

        return new ApiResponseDTO<>(true, "User transactions",
                transactionRepository.findByAccountNumber(accountNumber));
    }
}
