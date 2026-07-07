package com.nidhi.distributedstorage.repository;

import com.nidhi.distributedstorage.entity.SharedFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SharedFileRepository
        extends JpaRepository<SharedFile, Long> {

    List<SharedFile> findByOwnerEmail(String ownerEmail);

    List<SharedFile> findBySharedWith(String sharedWith);

}