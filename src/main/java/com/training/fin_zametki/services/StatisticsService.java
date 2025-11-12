package com.training.fin_zametki.services;

import com.training.fin_zametki.exceptionHandler.ResourceNotFoundException;
import com.training.fin_zametki.models.Transaction;
import com.training.fin_zametki.models.TransactionType;
import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.statistics.CategoryStatistics;
import com.training.fin_zametki.models.dto.statistics.PeriodStatisticsRequest;
import com.training.fin_zametki.models.dto.statistics.StatisticsResponse;
import com.training.fin_zametki.repositories.TransactionRepository;
import com.training.fin_zametki.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;


    public StatisticsResponse getUserStatistics(Long userId, PeriodStatisticsRequest period) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + userId));

        LocalDate from = period.getFrom() != null ? period.getFrom() : LocalDate.MIN;
        LocalDate to = period.getTo() != null ? period.getTo() : LocalDate.MAX;

        // получаем все транзакции пользователя за период
        List<Transaction> transactions = transactionRepository.findAll((root, query, cb) -> cb.and(
                cb.equal(root.get("user"), user),
                cb.between(root.get("date"), from, to)
        ));

        BigDecimal totalIncome = transactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal balance = totalIncome.subtract(totalExpense);

// группировка по категориям
        List<CategoryStatistics> categoryStats = transactions.stream()
                .collect(Collectors.groupingBy(t -> t.getCategory().getId()))
                .entrySet().stream()
                .map(entry -> {
                    Long categoryId = entry.getKey();
                    String categoryName = entry.getValue().get(0).getCategory().getName();
                    BigDecimal total = entry.getValue().stream()
                            .map(Transaction::getAmount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    return new CategoryStatistics(categoryId, categoryName, total);
                })
                .sorted(Comparator.comparing(CategoryStatistics::getTotalAmount).reversed())
                .toList();

        return StatisticsResponse.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .balance(balance)
                .categoryBreakdown(categoryStats)
                .build();
    }

}
