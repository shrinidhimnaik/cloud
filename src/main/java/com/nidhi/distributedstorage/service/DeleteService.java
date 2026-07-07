package com.nidhi.distributedstorage.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface DeleteService {

    ResponseEntity<String> deleteFile(
            String filename,
            Authentication authentication
    );

}