package com.training.fin_zametki.models.dto.statistics;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class CategoryStatistics {
    private Long categoryId;
    private String categoryName;
    private BigDecimal totalAmount;
}
