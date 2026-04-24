package com.qtuan.seafood.mappers;

import com.qtuan.seafood.dtos.responses.UserResponse;
import com.qtuan.seafood.models.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse mapToUserResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .role(user.getRole())
                .gender(user.getGender())
                .dateOfBirth(user.getDateOfBirth())
                .avatar(user.getAvatar())
                .updatedAt(user.getUpdateAt())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
