package com.qtuan.seafood.repositories;

import com.qtuan.seafood.models.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends MongoRepository<Cart,String> {
    public Optional<Cart> findByUserId(String id);
}
