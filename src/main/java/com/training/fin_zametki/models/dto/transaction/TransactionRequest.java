package com.training.fin_zametki.models.dto.transaction;

import lombok.Data;

import java.util.Date;

@Data
public class TransactionRequest {
    private String type;
    private int amount;
    private Date date;
    private String description;
    private int categoryId;
}
