package com.nidhi.distributedstorage.mapper;

import com.nidhi.distributedstorage.dto.response.TrashResponse;
import com.nidhi.distributedstorage.entity.Trash;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class TrashMapper {

    public TrashResponse toResponse(Trash trash) {

        if (trash == null) {
            return null;
        }

        TrashResponse response = new TrashResponse();

        response.setId(trash.getId());
        response.setFileId(trash.getFileId());
        response.setFileName(trash.getFileName());
        response.setOriginalName(trash.getOriginalName());
        response.setFileSize(trash.getFileSize());
        response.setMode(trash.getMode());
        response.setOwnerEmail(trash.getOwnerEmail());
        response.setDeletedBy(trash.getDeletedBy());
        response.setDeletedAt(trash.getDeletedAt());
        response.setPurgeAt(trash.getPurgeAt());

        long daysRemaining = Duration.between(
                LocalDateTime.now(),
                trash.getPurgeAt()
        ).toDays();

        response.setDaysRemaining(Math.max(daysRemaining, 0));

        return response;
    }

}
