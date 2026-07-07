package com.nidhi.distributedstorage.repository;

import com.nidhi.distributedstorage.entity.StorageNode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StorageNodeRepository
        extends JpaRepository<StorageNode, Long> {

    List<StorageNode> findByHealthyTrue();

    StorageNode findByPort(Integer port);

}