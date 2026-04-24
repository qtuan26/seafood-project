package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.ChangePasswordRequest;
import com.qtuan.seafood.dtos.requests.UserUpdateRequest;
import com.qtuan.seafood.dtos.responses.UserResponse;
import com.qtuan.seafood.models.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserService {
    public UserResponse getCurrentUser(HttpServletRequest request);

    public UserResponse getUserById(String id);

    public UserResponse updateUser(String id, MultipartFile avt, UserUpdateRequest userUpdateRequest);

    public List<UserResponse> getAllUser();

    public void deleteUser(String id);

    public User getUserLogin();

    boolean changePassword(ChangePasswordRequest changePasswordRequest);
}
