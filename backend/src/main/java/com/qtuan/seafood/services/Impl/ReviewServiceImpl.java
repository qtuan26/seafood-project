package com.qtuan.seafood.services.Impl;

import com.qtuan.seafood.dtos.requests.AddReviewRequest;
import com.qtuan.seafood.dtos.responses.ReviewResponse;
import com.qtuan.seafood.exception.ErrorCode;
import com.qtuan.seafood.exception.ErrorException;
import com.qtuan.seafood.mappers.ReviewMapper;
import com.qtuan.seafood.models.Product;
import com.qtuan.seafood.models.Review;
import com.qtuan.seafood.models.User;
import com.qtuan.seafood.repositories.ProductRepository;
import com.qtuan.seafood.repositories.ReviewRepository;
import com.qtuan.seafood.repositories.UserRepository;
import com.qtuan.seafood.services.ReviewService;
import com.qtuan.seafood.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final UserRepository userRepository;

    private final ProductRepository productRepository;

    private final ReviewRepository reviewRepository;

    private final ReviewMapper reviewMapper;

    private final UserService userService;



    @Override
    public ReviewResponse addReview(AddReviewRequest addReviewRequest) {
        User user = userService.getUserLogin();

        if(!productRepository.existsById(addReviewRequest.getProductId())){
            throw new ErrorException(ErrorCode.PRODUCT_NOT_FOUND);
        }

        Review review = Review.builder()
                .userId(user.getId())
                .productId(addReviewRequest.getProductId())
                .comment(addReviewRequest.getComment())
                .rating(addReviewRequest.getRating())
                .build();

        reviewRepository.save(review);

        return reviewMapper.mapperToReviewResponse(review);
    }

    @Override
    public List<ReviewResponse> getAllReviewOfProduct(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ErrorException(ErrorCode.PRODUCT_NOT_FOUND));

        // Lấy danh sách review
        List<Review> reviews = reviewRepository.findByProductIdOrderByCreatedAtDesc(product.getId());

        return reviews.stream()
                .map(review -> {
                    return reviewMapper.mapperToReviewResponse(review);
                })
                .collect(Collectors.toList());
    }

    @Override
    public void deleteReview(String id) {
        if(!reviewRepository.existsById(id)){
            throw new ErrorException(ErrorCode.REVIEW_NOT_FOUND);
        }
        reviewRepository.deleteById(id);
    }
}
