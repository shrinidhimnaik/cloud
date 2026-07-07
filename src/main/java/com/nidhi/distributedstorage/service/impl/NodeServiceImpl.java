package com.nidhi.distributedstorage.service.impl;

import com.nidhi.distributedstorage.service.NodeService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NodeServiceImpl implements NodeService {

    @Value("${storage.nodes}")
    private String storageNodes;

    private final RestTemplate restTemplate;

    public NodeServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public boolean isNodeHealthy(String nodeUrl) {

        try {

            ResponseEntity<String> response =
                    restTemplate.getForEntity(
                            nodeUrl + "/storage/health",
                            String.class
                    );

            return response.getStatusCode().is2xxSuccessful()
                    && "OK".equalsIgnoreCase(response.getBody());

        } catch (Exception e) {

            return false;

        }

    }

    @Override
    public String getHealthyNode() {

        String[] nodes = getAllNodes();

        for (String node : nodes) {

            if (isNodeHealthy(node)) {
                return node;
            }

        }

        return null;

    }

    @Override
    public String[] getAllNodes() {

        return storageNodes.split(",");

    }

    @Override
    public String resolveNodeUrl(Integer port) {

        if (port == null) {
            return null;
        }

        for (String node : getAllNodes()) {

            String trimmed = node.trim();
            String[] segments = trimmed.split(":");

            if (segments.length == 0) {
                continue;
            }

            try {
                int nodePort = Integer.parseInt(segments[segments.length - 1]);

                if (nodePort == port) {
                    return trimmed;
                }

            } catch (NumberFormatException ignored) {
                // segment wasn't a numeric port, skip
            }

        }

        return null;

    }

}