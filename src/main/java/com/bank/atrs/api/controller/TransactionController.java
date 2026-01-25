package com.bank.atrs.api.controller;
//
//import com.bank.atrs.common.dto.ApiResponseDTO;
//import com.bank.atrs.common.dto.TransactionRequestDTO;
//import com.bank.atrs.common.dto.TransactionResponseDTO;
//import com.bank.atrs.service.service.TransactionService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/transactions")
//public class TransactionController {
//
//    private final TransactionService transactionService;
//
//    public TransactionController(TransactionService transactionService) {
//        this.transactionService = transactionService;
//    }
//
//    @PostMapping
//    public ResponseEntity<ApiResponseDTO<TransactionResponseDTO>> createTransaction(
//            @RequestBody TransactionRequestDTO requestDTO) {
//
//        TransactionResponseDTO response =
//                transactionService.processTransaction(requestDTO);
//
//        return ResponseEntity.ok(
//                new ApiResponseDTO<>(true, "Transaction processed", response)
//        );
//    }
//}

import com.bank.atrs.common.dto.ApiResponseDTO;
import com.bank.atrs.common.dto.TransactionRequestDTO;
import com.bank.atrs.service.exception.BusinessException;
import com.bank.atrs.service.exception.ValidationException;
import com.bank.atrs.service.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponseDTO<?>> create(
            @RequestBody TransactionRequestDTO request) {

        try {

            // 🔹 Controller-level validation (request sanity)
            if (request == null) {
                throw new ValidationException("Request body is required");
            }

            if (request.getAccountNumber() == null ||
                request.getAccountNumber().isBlank()) {
                throw new ValidationException("Account number is mandatory");
            }

            if (request.getAmount() == null ||
                request.getAmount() <= 0) {
                throw new ValidationException("Amount must be greater than zero");
            }

            return ResponseEntity.ok(
                    new ApiResponseDTO<>(
                            true,
                            "Transaction processed successfully",
                            service.processTransaction(request)
                    )
            );

        } catch (ValidationException e) {

            return ResponseEntity.badRequest()
                    .body(new ApiResponseDTO<>(false, e.getMessage(), null));

        } catch (BusinessException e) {

            return ResponseEntity.unprocessableEntity()
                    .body(new ApiResponseDTO<>(false, e.getMessage(), null));

        } catch (Exception e) {

            // 🔹 Safety net (very important for production)
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(new ApiResponseDTO<>(false,
                            "Internal server error", null));
        }
    }
}