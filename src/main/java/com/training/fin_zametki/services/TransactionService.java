package com.training.fin_zametki.services;

import com.training.fin_zametki.exceptionHandler.ResourceNotFoundException;
import com.training.fin_zametki.mapper.TransactionMapper;
import com.training.fin_zametki.models.Category;
import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.Transaction;
import com.training.fin_zametki.models.dto.transaction.TransactionFilterRequest;
import com.training.fin_zametki.models.dto.transaction.TransactionRequest;
import com.training.fin_zametki.models.dto.transaction.TransactionResponse;
import com.training.fin_zametki.repositories.CategoryRepository;
import com.training.fin_zametki.repositories.TransactionRepository;
import com.training.fin_zametki.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionMapper transactionMapper;


    public List<TransactionResponse> getAllTransactionsByUser(Long userId) {
        User user = getUserOrThrow(userId);
        return transactionRepository.findAllByUser(user)
                .stream()
                .map(transactionMapper::toResponse)
                .collect(Collectors.toList());
    }

    public TransactionResponse getTransactionById(Long userId, Long transactionId) {
        User user = getUserOrThrow(userId);
        Transaction transaction = transactionRepository.findAllByIdAndUser(transactionId,user)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
        return transactionMapper.toResponse(transaction);
    }

    @Transactional
    public TransactionResponse createTransaction(Long userId, TransactionRequest  transactionRequest) {
        User user = getUserOrThrow(userId);
        Category category = categoryRepository.findById(transactionRequest.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        if(!category.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Category id not found");
        }
        Transaction transaction = transactionMapper.toEntity(transactionRequest);
        transaction.setUser(user);
        transaction.setCategory(category);
        transaction.setCurrency(user.getCurrency());
        transaction.setCreatedAt(LocalDateTime.now());

        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toResponse(savedTransaction);
    }

    @Transactional
    public TransactionResponse updateTransaction(Long userId, Long transactionId, TransactionRequest transactionRequest) {
        User user = getUserOrThrow(userId);

        Transaction updatedTransaction = transactionRepository.findAllByIdAndUser(transactionId,user)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
        Category category = categoryRepository.findById(transactionRequest.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        if(!category.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Category id not found");
        }
        updatedTransaction.setAmount(transactionRequest.getAmount());
        updatedTransaction.setType(transactionRequest.getType());
        updatedTransaction.setDescription(transactionRequest.getDescription());
        updatedTransaction.setDate(transactionRequest.getDate());
        updatedTransaction.setCategory(category);

        Transaction savedTransaction = transactionRepository.save(updatedTransaction);
        return transactionMapper.toResponse(savedTransaction);
    }

    @Transactional
    public void deleteTransactionById(Long userId, Long transactionId) {
        User user = getUserOrThrow(userId);
        Transaction transaction = transactionRepository.findAllByIdAndUser(transactionId,user)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
        transactionRepository.delete(transaction);

    }
    public List<TransactionResponse> getFilteredTransactions(Long userId, TransactionFilterRequest filter) {
        User user = getUserOrThrow(userId);

        return transactionRepository.findAll((root, query, cb) -> {
                    List<Predicate> predicates = new ArrayList<>();
                    predicates.add(cb.equal(root.get("user"), user));

                    if (filter.getType() != null) {
                        predicates.add(cb.equal(root.get("type"), filter.getType()));
                    }
                    if (filter.getMinAmount() != null) {
                        predicates.add(cb.greaterThanOrEqualTo(root.get("amount"), filter.getMinAmount()));
                    }
                    if (filter.getMaxAmount() != null) {
                        predicates.add(cb.lessThanOrEqualTo(root.get("amount"), filter.getMaxAmount()));
                    }
                    if (filter.getFrom() != null) {
                        predicates.add(cb.greaterThanOrEqualTo(root.get("date"), filter.getFrom()));
                    }
                    if (filter.getTo() != null) {
                        predicates.add(cb.lessThanOrEqualTo(root.get("date"), filter.getTo()));
                    }
                    if (filter.getCategoryId() != null) {
                        predicates.add(cb.equal(root.get("category").get("id"), filter.getCategoryId()));
                    }

                    return cb.and(predicates.toArray(new Predicate[0]));
                }).stream()
                .map(transactionMapper::toResponse)
                .collect(Collectors.toList());
    }




    // --- Вспомогательный метод ---
    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + userId + " not found"));
    }

}
