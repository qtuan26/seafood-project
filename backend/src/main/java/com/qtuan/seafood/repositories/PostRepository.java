package com.qtuan.seafood.repositories;

import com.qtuan.seafood.models.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<Post,String> {
}
