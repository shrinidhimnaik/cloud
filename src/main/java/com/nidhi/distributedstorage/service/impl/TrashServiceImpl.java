package com.nidhi.distributedstorage.service.impl;

import com.nidhi.distributedstorage.dto.response.TrashResponse;
import com.nidhi.distributedstorage.entity.FileMetadata;
import com.nidhi.distributedstorage.entity.Trash;
import com.nidhi.distributedstorage.exception.ResourceNotFoundException;
import com.nidhi.distributedstorage.exception.UnauthorizedException;
import com.nidhi.distributedstorage.mapper.TrashMapper;
import com.nidhi.distributedstorage.repository.FileMetadataRepository;
import com.nidhi.distributedstorage.repository.TrashRepository;
import com.nidhi.distributedstorage.service.NodeService;
import com.nidhi.distributedstorage.service.TrashService;
import com.nidhi.distributedstorage.utils.StorageConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrashServiceImpl implements TrashService {

    private static final Logger log = LoggerFactory.getLogger(TrashServiceImpl.class);

    @Value("${trash.retention.days:" + StorageConstants.DEFAULT_TRASH_RETENTION_DAYS + "}")
    private int retentionDays;

    private final FileMetadataRepository fileMetadataRepository;
    private final TrashRepository trashRepository;
    private final TrashMapper trashMapper;
    private final NodeService nodeService;
    private final RestTemplate restTemplate;

    public TrashServiceImpl(
            FileMetadataRepository fileMetadataRepository,
            TrashRepository trashRepository,
            TrashMapper trashMapper,
            NodeService nodeService,
            RestTemplate restTemplate
    ) {
        this.fileMetadataRepository = fileMetadataRepository;
        this.trashRepository = trashRepository;
        this.trashMapper = trashMapper;
        this.nodeService = nodeService;
        this.restTemplate = restTemplate;
    }

    @Override
    public List<TrashResponse> moveToTrashByFilename(
            String filename,
            Authentication authentication
    ) {

        String email = requireEmail(authentication);

        List<FileMetadata> candidates = fileMetadataRepository
                .findByUserEmailAndFileNameAndDeletedFalse(email, filename);

        List<TrashResponse> moved = new ArrayList<>();

        for (FileMetadata file : candidates) {

            if (!StorageConstants.UPLOADED.equals(file.getStatus())) {
                continue;
            }

            LocalDateTime now = LocalDateTime.now();

            file.setDeleted(true);
            file.setDeletedAt(now);
            file.setDeletedBy(email);
            fileMetadataRepository.save(file);

            Trash trash = new Trash();
            trash.setFileId(file.getId());
            trash.setFileName(file.getFileName());
            trash.setOriginalName(file.getOriginalName());
            trash.setFileSize(file.getFileSize());
            trash.setNodePort(file.getNodePort());
            trash.setMode(file.getMode());
            trash.setOwnerEmail(email);
            trash.setDeletedBy(email);
            trash.setDeletedAt(now);
            trash.setPurgeAt(now.plusDays(retentionDays));

            Trash saved = trashRepository.save(trash);

            log.info("File '{}' (id={}) moved to trash by {}", filename, file.getId(), email);

            moved.add(trashMapper.toResponse(saved));
        }

        return moved;
    }

    @Override
    public List<TrashResponse> getMyTrash(Authentication authentication) {

        String email = requireEmail(authentication);

        return trashRepository.findByOwnerEmailOrderByDeletedAtDesc(email)
                .stream()
                .map(trashMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TrashResponse restore(Long fileId, Authentication authentication) {

        String email = requireEmail(authentication);

        Trash trash = trashRepository.findByFileIdAndOwnerEmail(fileId, email)
                .orElseThrow(() -> new ResourceNotFoundException(StorageConstants.TRASH_ENTRY_NOT_FOUND));

        FileMetadata file = fileMetadataRepository.findByIdAndUserEmail(fileId, email)
                .orElseThrow(() -> new ResourceNotFoundException(StorageConstants.FILE_NOT_FOUND));

        file.setDeleted(false);
        file.setDeletedAt(null);
        file.setDeletedBy(null);
        fileMetadataRepository.save(file);

        TrashResponse response = trashMapper.toResponse(trash);

        trashRepository.delete(trash);

        log.info("File '{}' (id={}) restored by {}", file.getFileName(), fileId, email);

        return response;
    }

    @Override
    public void deleteForever(Long fileId, Authentication authentication) {

        String email = requireEmail(authentication);

        Trash trash = trashRepository.findByFileIdAndOwnerEmail(fileId, email)
                .orElseThrow(() -> new ResourceNotFoundException(StorageConstants.TRASH_ENTRY_NOT_FOUND));

        purgeTrashEntry(trash);
    }

    @Override
    public int emptyTrash(Authentication authentication) {

        String email = requireEmail(authentication);

        List<Trash> entries = trashRepository.findByOwnerEmailOrderByDeletedAtDesc(email);

        for (Trash trash : entries) {
            purgeTrashEntry(trash);
        }

        log.info("Emptied trash for {} ({} files purged)", email, entries.size());

        return entries.size();
    }

    @Override
    public int purgeExpired() {

        List<Trash> expired = trashRepository.findByPurgeAtBefore(LocalDateTime.now());

        for (Trash trash : expired) {
            purgeTrashEntry(trash);
        }

        if (!expired.isEmpty()) {
            log.info("Automatic trash cleanup purged {} expired file(s)", expired.size());
        }

        return expired.size();
    }

    private void purgeTrashEntry(Trash trash) {

        Optional<FileMetadata> fileOpt = fileMetadataRepository.findById(trash.getFileId());

        if (fileOpt.isPresent()) {

            FileMetadata file = fileOpt.get();

            if (StorageConstants.UPLOADED.equals(file.getStatus())) {

                String nodeUrl = nodeService.resolveNodeUrl(file.getNodePort());

                if (nodeUrl != null) {
                    try {
                        restTemplate.delete(nodeUrl + "/storage/delete/" + file.getFileName());
                    } catch (Exception e) {
                        log.warn(
                                "Failed to remove file '{}' from storage node {} during purge: {}",
                                file.getFileName(),
                                nodeUrl,
                                e.getMessage()
                        );
                    }
                }
            }

            fileMetadataRepository.deleteById(file.getId());
        }

        trashRepository.delete(trash);
    }

    private String requireEmail(Authentication authentication) {

        if (authentication == null || authentication.getName() == null) {
            throw new UnauthorizedException(StorageConstants.UNAUTHORIZED);
        }

        return authentication.getName();
    }

}
