package com.nidhi.distributedstorage.service;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface DownloadService {

    ResponseEntity<ByteArrayResource> downloadFile(
            String filename,
            Authentication authentication
    );

    ResponseEntity<ByteArrayResource> previewFile(
            String filename,
            Authentication authentication
    );

}