package com.nidhi.distributedstorage.repository;

import com.nidhi.distributedstorage.entity.Trash;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TrashRepository extends JpaRepository<Trash, Long> {

    List<Trash> findByOwnerEmailOrderByDeletedAtDesc(String ownerEmail);

    Optional<Trash> findByFileIdAndOwnerEmail(Long fileId, String ownerEmail);

    List<Trash> findByPurgeAtBefore(LocalDateTime time);

    void deleteByFileId(Long fileId);

}
