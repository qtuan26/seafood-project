package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.AddReviewRequest;
import com.qtuan.seafood.dtos.responses.ReviewResponse;

import java.util.List;

public interface ReviewService {
    public ReviewResponse addReview(AddReviewRequest addReviewRequest);

    public List<ReviewResponse> getAllReviewOfProduct(String productId);

    public void deleteReview(String id);
}
