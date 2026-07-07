package com.nidhi.distributedstorage.service.impl;

import com.nidhi.distributedstorage.entity.FileMetadata;
import com.nidhi.distributedstorage.repository.FileMetadataRepository;
import com.nidhi.distributedstorage.service.StorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.ByteArrayResource;

import java.util.List;

@Service
public class StorageServiceImpl implements StorageService {

    @Value("${storage.nodes}")
    private String storageNodesConfig;

    private final FileMetadataRepository fileMetadataRepository;

    private final RestTemplate restTemplate;

    public StorageServiceImpl(
            FileMetadataRepository fileMetadataRepository,
            RestTemplate restTemplate
    ) {
        this.fileMetadataRepository = fileMetadataRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public ResponseEntity<String> upload(
            MultipartFile file,
            String mode,
            Authentication authentication) {

        return null;
    }

    @Override
    public ResponseEntity<List<FileMetadata>> getMyFiles(
            Authentication authentication) {

        return null;
    }

    @Override
    public ResponseEntity<String> deleteFile(
            String filename,
            Authentication authentication) {

        return null;
    }

    @Override
    public ResponseEntity<ByteArrayResource> download(
            String filename,
            Authentication authentication) {

        return null;
    }

    @Override
    public ResponseEntity<ByteArrayResource> preview(
            String filename,
            Authentication authentication) {

        return null;
    }

}