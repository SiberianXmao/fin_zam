package com.training.fin_zametki.services;

import com.training.fin_zametki.models.dto.transaction.TransactionDTO;
import com.training.fin_zametki.models.Transaction;
import com.training.fin_zametki.repositories.CategoryRepository;
import com.training.fin_zametki.repositories.TransactionRepository;
import com.training.fin_zametki.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository, CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

//    public TransactionDTO createTransaction(int userId, TransactionRequest request) {
//        User user = userRepository.findById(userId).orElseThrow();
//        Category category = request.getCategoryId() != null
//                ? categoryRepository.findById(request.getCategoryId()).orElse(null)
//                : null;
//
//        Transaction transaction = Transaction.builder()
//                .type(request.getType())
//                .amount(request.getAmount())
//                .date(request.getDate())
//                .description(request.getDescription())
//                .user(user)
//                .category(category)
//                .build();
//
//        transaction = transactionRepository.save(transaction);
//        return mapToDto(transaction);
//    }

    public List<TransactionDTO> getUserTransactions(int userId) {
        return transactionRepository.findByUserId(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private TransactionDTO mapToDto(Transaction transaction) {
        return TransactionDTO.builder()
                .id(transaction.getId())
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .date(transaction.getDate())
                .description(transaction.getDescription())
                .categoryId(transaction.getCategory() != null ? transaction.getCategory().getId() : null)
                .userId(transaction.getUser().getId())
                .build();
    }



}
