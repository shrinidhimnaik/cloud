package com.nidhi.distributedstorage.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.multipart.MultipartFile;

public interface UploadService {

    ResponseEntity<String> uploadFile(
            MultipartFile file,
            String mode,
            Authentication authentication
    );

}