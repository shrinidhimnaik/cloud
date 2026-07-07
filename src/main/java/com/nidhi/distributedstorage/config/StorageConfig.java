package com.nidhi.distributedstorage.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfig {

    @Value("${storage.nodes}")
    private String storageNodes;

    public String[] getStorageNodes() {
        return storageNodes.split(",");
    }

}