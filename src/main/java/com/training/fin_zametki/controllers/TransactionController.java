package com.training.fin_zametki.controllers;

import com.training.fin_zametki.models.dto.transaction.TransactionDTO;
import com.training.fin_zametki.models.dto.transaction.TransactionFilterRequest;
import com.training.fin_zametki.models.dto.transaction.TransactionRequest;
import com.training.fin_zametki.models.dto.transaction.TransactionResponse;
import com.training.fin_zametki.services.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/transactions")
@RequiredArgsConstructor
@Valid
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getTransactions(
            @PathVariable("userId") Long userId
    ) {
        List<TransactionResponse> transactionResponses = transactionService.getAllTransactionsByUser(userId);
        return ResponseEntity.ok(transactionResponses);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable("userId") Long userId,
            @PathVariable("transactionId") Long transactionId
    ) {
        TransactionResponse transactionResponse = transactionService.getTransactionById(userId, transactionId);
        return ResponseEntity.ok(transactionResponse);
    }

    // контроллер для фильтрации по типу, категории и дате

    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @PathVariable("userId") Long userId,
            @Valid @RequestBody TransactionRequest request
    ) {
        TransactionResponse createTransactionResponse = transactionService.createTransaction(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createTransactionResponse);
    }

    @PutMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> updateTransaction(
            @PathVariable("userId") Long userId,
            @PathVariable("transactionId") Long transactionId,
            @Valid @RequestBody TransactionRequest request)
    {
        TransactionResponse updateTransactionResponse = transactionService.updateTransaction(userId, transactionId, request);
        return ResponseEntity.ok(updateTransactionResponse);
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable("userId") Long userId,
            @PathVariable("transactionId") Long transactionId
    ) {
        transactionService.deleteTransactionById(userId, transactionId);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/filter")
    public ResponseEntity<List<TransactionResponse>> filterTransactions(
            @PathVariable("userId") Long userId,
            @RequestBody TransactionFilterRequest filter
    ) {
        List<TransactionResponse> filtered = transactionService.getFilteredTransactions(userId, filter);
        return ResponseEntity.ok(filtered);
    }






}
