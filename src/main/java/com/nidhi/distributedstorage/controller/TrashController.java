package com.nidhi.distributedstorage.controller;

import com.nidhi.distributedstorage.dto.response.ApiResponse;
import com.nidhi.distributedstorage.dto.response.TrashResponse;
import com.nidhi.distributedstorage.service.TrashService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trash")
@CrossOrigin(origins = "*")
public class TrashController {

    private final TrashService trashService;

    public TrashController(TrashService trashService) {
        this.trashService = trashService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TrashResponse>>> getMyTrash(
            Authentication authentication
    ) {

        List<TrashResponse> trash = trashService.getMyTrash(authentication);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Trash retrieved successfully", trash)
        );
    }

    @PostMapping("/restore/{fileId}")
    public ResponseEntity<ApiResponse<TrashResponse>> restore(
            @PathVariable Long fileId,
            Authentication authentication
    ) {

        TrashResponse restored = trashService.restore(fileId, authentication);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "File restored successfully", restored)
        );
    }

    @DeleteMapping("/{fileId}")
    public ResponseEntity<ApiResponse<Void>> deleteForever(
            @PathVariable Long fileId,
            Authentication authentication
    ) {

        trashService.deleteForever(fileId, authentication);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "File permanently deleted", null)
        );
    }

    @DeleteMapping("/empty")
    public ResponseEntity<ApiResponse<Integer>> emptyTrash(
            Authentication authentication
    ) {

        int purged = trashService.emptyTrash(authentication);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Trash emptied successfully", purged)
        );
    }

}
