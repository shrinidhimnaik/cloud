package com.nidhi.distributedstorage.service;

public interface NodeService {

    boolean isNodeHealthy(String nodeUrl);

    String getHealthyNode();

    String[] getAllNodes();

    String resolveNodeUrl(Integer port);

}