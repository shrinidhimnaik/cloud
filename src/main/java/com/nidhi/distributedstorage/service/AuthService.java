package com.nidhi.distributedstorage.service;

import com.nidhi.distributedstorage.auth.SyncUserRequest;
import org.springframework.http.ResponseEntity;

public interface AuthService {

    ResponseEntity<String> syncFirebaseUser(
            SyncUserRequest request
    );

}