package com.training.fin_zametki.models.dto.transaction;

import com.training.fin_zametki.models.TransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionResponse {
    private Long id;
    private Long userId;
    private Long categoryId;
    private BigDecimal amount;
    private TransactionType type;
    private String currency;
    private String description;
    private LocalDate date;
}
