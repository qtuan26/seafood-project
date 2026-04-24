package com.qtuan.seafood.mappers;

import com.qtuan.seafood.dtos.responses.ProductResponse;
import com.qtuan.seafood.exception.ErrorCode;
import com.qtuan.seafood.exception.ErrorException;
import com.qtuan.seafood.models.Category;
import com.qtuan.seafood.models.Product;
import com.qtuan.seafood.models.Review;
import com.qtuan.seafood.repositories.CategoryRepository;
import com.qtuan.seafood.repositories.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductMapper {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    public ProductResponse mapperToProductResponse(Product product){


        int reviewCount = reviewRepository.countByProductId(product.getId());
        List<Review> reviews = reviewRepository.findByProductId(product.getId())
                .orElseThrow(() -> new ErrorException(ErrorCode.PRODUCT_NOT_FOUND));

        double avgRating = reviews.stream()
                .mapToInt(Review::getRating)   // đây mới là method reference đúng
                .average()
                .orElse(0.0);


        avgRating = Math.round(avgRating * 10.0) / 10.0; // làm tròn 1 chữ số

        Category category = categoryRepository.findById(product.getCategoryId())
                .orElseThrow(() -> new ErrorException(ErrorCode.CATEGORY_NOT_FOUND));


        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .originalPrice(product.getOriginalPrice())
                .price(product.getPrice())
                .weight(product.getWeight())
                .categoryId(product.getCategoryId())
                .categoryName(category.getName())
                .origin(product.getOrigin())
                .avgRating(avgRating)
                .inAuction(product.isInAuction())
                .description(product.getDescription())
                .reviewCount(reviewCount)
                .images(product.getImages())
                .inStock(product.isInStock())
                .build();
    }
}
