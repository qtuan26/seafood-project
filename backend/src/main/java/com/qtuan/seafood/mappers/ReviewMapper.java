package com.qtuan.seafood.mappers;

import com.qtuan.seafood.dtos.responses.ReviewResponse;
import com.qtuan.seafood.exception.ErrorCode;
import com.qtuan.seafood.exception.ErrorException;
import com.qtuan.seafood.models.Review;
import com.qtuan.seafood.models.User;
import com.qtuan.seafood.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    @Autowired
    private UserRepository userRepository;

    public ReviewResponse mapperToReviewResponse(Review review){

        User user = userRepository.findById(review.getUserId())
                .orElseThrow(() -> new ErrorException(ErrorCode.USER_NOT_FOUND));

        return ReviewResponse.builder()
                .id(review.getId())
                .productId(review.getProductId())
                .user(user.getFullName())
                .comment(review.getComment())
                .rating(review.getRating())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
