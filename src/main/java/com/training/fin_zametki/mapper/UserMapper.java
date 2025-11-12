package com.training.fin_zametki.mapper;


import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.user.UserRequest;
import com.training.fin_zametki.models.dto.user.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // UserRequest -> User
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "transactions", ignore = true)
    User toEntity(UserRequest dto);

    // User -> UserResponse
    UserResponse toResponse(User entity);
}