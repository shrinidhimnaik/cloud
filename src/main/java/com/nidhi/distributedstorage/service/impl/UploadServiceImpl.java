package com.nidhi.distributedstorage.service.impl;

import com.nidhi.distributedstorage.entity.FileMetadata;
import com.nidhi.distributedstorage.repository.FileMetadataRepository;
import com.nidhi.distributedstorage.service.UploadService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadServiceImpl implements UploadService {

    @Value("${storage.nodes}")
    private String storageNodesConfig;

    private final FileMetadataRepository repository;

    private final RestTemplate restTemplate;

    public UploadServiceImpl(
            FileMetadataRepository repository,
            RestTemplate restTemplate
    ) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @Override
    public ResponseEntity<String> uploadFile(
            MultipartFile file,
            String mode,
            Authentication authentication
    ) {

        if(authentication==null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("User not authenticated");
        }

        if(file==null || file.isEmpty()){
            return ResponseEntity.badRequest()
                    .body("File is empty");
        }

        if(mode.equalsIgnoreCase("replication")){
            return uploadReplication(file,authentication.getName());
        }

        return uploadLoadBalancing(file,authentication.getName());

    }

    private ResponseEntity<String> uploadReplication(
            MultipartFile file,
            String email
    ){

        return ResponseEntity.ok("Replication Upload Coming Next");

    }

    private ResponseEntity<String> uploadLoadBalancing(
            MultipartFile file,
            String email
    ){

        return ResponseEntity.ok("Load Balancing Upload Coming Next");

    }

}