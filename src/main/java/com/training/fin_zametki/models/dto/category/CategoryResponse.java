package com.training.fin_zametki.models.dto.category;

import com.training.fin_zametki.models.TransactionType;
import lombok.Data;

@Data
public class CategoryResponse {

    private Long id;
    private Long userId;
    private String name;
    private TransactionType type;

}
