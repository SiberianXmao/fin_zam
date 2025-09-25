package com.training.fin_zametki.models.dto.transaction;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class TransactionDTO {
    private int id;
    private String type;
    private int amount;
    private Date date;
    private String description;
    private int categoryId;
    private int userId;

}
