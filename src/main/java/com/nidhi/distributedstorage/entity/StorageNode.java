package com.nidhi.distributedstorage.entity;

import jakarta.persistence.*;

@Entity
@Table(name="storage_nodes")
public class StorageNode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nodeName;

    private Integer port;

    private String url;

    private boolean healthy=true;

    public StorageNode(){}

    public Long getId(){ return id; }

    public void setId(Long id){ this.id=id; }

    public String getNodeName(){ return nodeName; }

    public void setNodeName(String nodeName){ this.nodeName=nodeName; }

    public Integer getPort(){ return port; }

    public void setPort(Integer port){ this.port=port; }

    public String getUrl(){ return url; }

    public void setUrl(String url){ this.url=url; }

    public boolean isHealthy(){ return healthy; }

    public void setHealthy(boolean healthy){ this.healthy=healthy; }

}