package com.training.fin_zametki.mapper;


import com.training.fin_zametki.models.Transaction;
import com.training.fin_zametki.models.dto.transaction.TransactionRequest;
import com.training.fin_zametki.models.dto.transaction.TransactionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    // TransactionRequest -> Transaction
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)      // подставляется вручную в сервисе
    @Mapping(target = "category", ignore = true)  // подставляется вручную в сервисе
    @Mapping(target = "currency", ignore = true)  // задаём валюту пользователя в сервисе
    @Mapping(target = "createdAt", ignore = true)
    Transaction toEntity(TransactionRequest dto);

    // Transaction -> TransactionResponse
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "category.id", target = "categoryId")
    TransactionResponse toResponse(Transaction entity);
}
