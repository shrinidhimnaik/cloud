package com.nidhi.distributedstorage.service;

import com.nidhi.distributedstorage.entity.FileMetadata;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface StorageService {

    ResponseEntity<String> upload(
            MultipartFile file,
            String mode,
            Authentication authentication
    );

    ResponseEntity<List<FileMetadata>> getMyFiles(
            Authentication authentication
    );

    ResponseEntity<String> deleteFile(
            String filename,
            Authentication authentication
    );

    ResponseEntity<ByteArrayResource> download(
            String filename,
            Authentication authentication
    );

    ResponseEntity<ByteArrayResource> preview(
            String filename,
            Authentication authentication
    );

}