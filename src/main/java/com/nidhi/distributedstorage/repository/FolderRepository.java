package com.nidhi.distributedstorage.repository;

import com.nidhi.distributedstorage.entity.Folder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FolderRepository
        extends JpaRepository<Folder, Long> {

    List<Folder> findByUserEmail(String userEmail);

    boolean existsByUserEmailAndFolderName(
            String userEmail,
            String folderName
    );

}