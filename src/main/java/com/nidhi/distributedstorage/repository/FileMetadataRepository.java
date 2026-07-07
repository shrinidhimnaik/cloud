package com.nidhi.distributedstorage.repository;

import com.nidhi.distributedstorage.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface FileMetadataRepository
        extends JpaRepository<FileMetadata, Long> {

    List<FileMetadata> findByUserEmail(String userEmail);

    List<FileMetadata> findByUserEmailAndDeletedFalse(String userEmail);

    List<FileMetadata> findByUserEmailAndDeletedTrue(String userEmail);

    List<FileMetadata> findByUserEmailAndFileName(
            String userEmail,
            String fileName
    );

    List<FileMetadata> findByUserEmailAndFileNameAndDeletedFalse(
            String userEmail,
            String fileName
    );

    Optional<FileMetadata> findByIdAndUserEmail(
            Long id,
            String userEmail
    );

    List<FileMetadata> findByFileName(String fileName);

    List<FileMetadata> findByFileNameAndStatus(
            String fileName,
            String status
    );

    List<FileMetadata> findByStatus(String status);

    List<FileMetadata> findByMode(String mode);

    Optional<FileMetadata> findById(Long id);

    @Transactional
    void deleteByFileName(String fileName);

}