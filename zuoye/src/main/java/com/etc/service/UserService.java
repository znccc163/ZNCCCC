package com.etc.service;

import com.etc.dto.LoginRequest;
import com.etc.dto.RegisterRequest;
import com.etc.dto.UserDTO;
import com.etc.entity.User;

public interface UserService {
    UserDTO register(RegisterRequest request);
    String login(LoginRequest request);
    User getUserById(Long id);
    User getUserByUsername(String username);
    void updateUser(User user);
}
