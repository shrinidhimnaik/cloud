package com.nidhi.distributedstorage.service.impl;

import com.nidhi.distributedstorage.auth.SyncUserRequest;
import com.nidhi.distributedstorage.entity.User;
import com.nidhi.distributedstorage.repository.UserRepository;
import com.nidhi.distributedstorage.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public ResponseEntity<String> syncFirebaseUser(SyncUserRequest request) {

        if (request == null) {
            return ResponseEntity.badRequest()
                    .body("Request cannot be null");
        }

        if (request.getEmail() == null ||
                request.getEmail().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body("Email is required");
        }

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseGet(User::new);

        user.setEmail(request.getEmail());

        if (request.getName() != null &&
                !request.getName().trim().isEmpty()) {

            user.setName(request.getName());

        } else if (user.getName() == null) {

            user.setName(
                    request.getEmail().split("@")[0]
            );
        }

        if (user.getPassword() == null) {
            user.setPassword("FIREBASE_EXTERNAL_AUTH");
        }

        userRepository.save(user);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("User synchronized successfully");
    }
}