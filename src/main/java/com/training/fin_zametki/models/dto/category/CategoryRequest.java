package com.training.fin_zametki.models.dto.category;

import com.training.fin_zametki.models.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Category name is required")
    @Size(max = 100)
    private String name;

    @NotNull(message = "Category type is required")
    private TransactionType type;

}
