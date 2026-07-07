package com.nidhi.distributedstorage.service;

import com.nidhi.distributedstorage.dto.response.TrashResponse;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface TrashService {

    /**
     * Soft-deletes every non-deleted, successfully uploaded file owned by the
     * authenticated user that matches the given filename, moving each one
     * into the trash instead of physically destroying it.
     */
    List<TrashResponse> moveToTrashByFilename(
            String filename,
            Authentication authentication
    );

    /**
     * Returns the authenticated user's trash, most recently deleted first.
     */
    List<TrashResponse> getMyTrash(Authentication authentication);

    /**
     * Restores a single file identified by its file_metadata id back into
     * the user's active files, removing it from the trash.
     */
    TrashResponse restore(Long fileId, Authentication authentication);

    /**
     * Permanently deletes a single trashed file: removes it from its
     * storage node (if present) and deletes both its file_metadata and
     * trash rows.
     */
    void deleteForever(Long fileId, Authentication authentication);

    /**
     * Permanently deletes every file currently in the authenticated user's
     * trash.
     */
    int emptyTrash(Authentication authentication);

    /**
     * Scheduled maintenance operation: permanently purges every trashed
     * file whose retention period has expired. Returns the number of
     * files purged.
     */
    int purgeExpired();

}
