package com.nidhi.distributedstorage.service;

import com.nidhi.distributedstorage.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse getUserByEmail(String email);

    List<UserResponse> getAllUsers();

}