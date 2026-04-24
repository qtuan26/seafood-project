package com.qtuan.seafood.mappers;

import com.qtuan.seafood.dtos.responses.CategoryResponse;
import com.qtuan.seafood.models.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    public CategoryResponse mapperToCategoryResponse(Category category){
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

}
