package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.UserLoginRequest;
import com.priyanshu.releasetrack.dto.UserRegisterRequest;
import com.priyanshu.releasetrack.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse registerUser(UserRegisterRequest request);
    UserResponse loginUser(UserLoginRequest request);
    List<UserResponse> getAllUsers();
}
