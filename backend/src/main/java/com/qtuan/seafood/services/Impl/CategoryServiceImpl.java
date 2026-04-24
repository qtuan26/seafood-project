package com.qtuan.seafood.services.Impl;

import com.qtuan.seafood.dtos.requests.CategoryRequest;
import com.qtuan.seafood.dtos.responses.CategoryResponse;
import com.qtuan.seafood.exception.ErrorCode;
import com.qtuan.seafood.exception.ErrorException;
import com.qtuan.seafood.mappers.CategoryMapper;
import com.qtuan.seafood.models.Category;
import com.qtuan.seafood.repositories.CategoryRepository;
import com.qtuan.seafood.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    private final CategoryMapper categoryMapper;


    @Override
    public CategoryResponse addCategory(CategoryRequest categoryRequest) {
        boolean existName = categoryRepository.existsByName(categoryRequest.getName());
        if(existName){
            throw new ErrorException(ErrorCode.CATEGORY_NAME_EXISTS);
        }
        Category category = Category.builder()
                .name(categoryRequest.getName())
                .description(categoryRequest.getDescription())
                .build();
        categoryRepository.save(category);

        return categoryMapper.mapperToCategoryResponse(category);
    }

    @Override
    public List<CategoryResponse> getAllCategory() {
        List<Category> listCategory = categoryRepository.findAll();
        return listCategory.stream()
                .map(category -> {
                    return categoryMapper.mapperToCategoryResponse(category);
                })
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse updateCategory(String id,CategoryRequest categoryRequest) {
        if(!categoryRepository.existsById(id)){
            throw new ErrorException(ErrorCode.CATEGORY_NOT_FOUND);
        }

        Category category = Category.builder()
                .name(categoryRequest.getName())
                .description(categoryRequest.getDescription())
                .build();
        categoryRepository.save(category);
        return categoryMapper.mapperToCategoryResponse(category);
    }

    @Override
    public void deleteCategory(String id) {
        if(!categoryRepository.existsById(id)){
            throw new ErrorException(ErrorCode.CATEGORY_NOT_FOUND);
        }
        categoryRepository.deleteById(id);
    }
}
