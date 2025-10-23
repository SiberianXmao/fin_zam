package com.training.fin_zametki.controllers;

import com.training.fin_zametki.models.dto.transaction.TransactionDTO;
import com.training.fin_zametki.models.dto.transaction.TransactionRequest;
import com.training.fin_zametki.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // создать транзакцию
    @PostMapping
    public ResponseEntity<TransactionDTO> createTransaction(
            @RequestBody TransactionRequest request,
            Principal principal
            ) {
        int userId = Integer.parseInt(principal.getName());
        // todo
         return null;
    }

    // получить все транзакции пользователя
    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getTransactions(Principal principal) {
        int userId = Integer.parseInt(principal.getName());
        return ResponseEntity.ok(transactionService.getUserTransactions(userId));
    }
}
