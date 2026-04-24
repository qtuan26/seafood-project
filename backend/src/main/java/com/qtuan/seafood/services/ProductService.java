package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.AddProductRequest;
import com.qtuan.seafood.dtos.requests.UpdateProductRequest;
import com.qtuan.seafood.dtos.responses.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductService {
    public ProductResponse addProduct(AddProductRequest addProductRequest, List<MultipartFile> images);

    public List<ProductResponse> getAllProduct();

    public List<ProductResponse> getProductByCategoryId(String cateId);

    public ProductResponse updateProduct(String id, UpdateProductRequest updateProductRequest, List<MultipartFile> images);

    public ProductResponse getProductById(String id);

    public void deleteProduct(String id);

    public List<ProductResponse> getAuctionProducts();

    public List<ProductResponse> getAllProductsIncludingAuctions();
}
