package com.training.fin_zametki.mapper;

import com.training.fin_zametki.models.Category;
import com.training.fin_zametki.models.dto.category.CategoryRequest;
import com.training.fin_zametki.models.dto.category.CategoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // CategoryRequest -> Category
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "transactions", ignore = true)
    @Mapping(target = "user", ignore = true) // user подставляется вручную из UserRepository
    Category toEntity(CategoryRequest dto);

    // Category -> CategoryResponse
    @Mapping(source = "user.id", target = "userId")
    CategoryResponse toResponse(Category entity);
}
