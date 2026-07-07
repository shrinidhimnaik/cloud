package com.nidhi.distributedstorage.mapper;

import com.nidhi.distributedstorage.dto.response.FileResponse;
import com.nidhi.distributedstorage.entity.FileMetadata;
import org.springframework.stereotype.Component;

@Component
public class FileMapper {

    public FileResponse toResponse(FileMetadata file){

        if(file==null){
            return null;
        }

        FileResponse response=new FileResponse();

        response.setId(file.getId());
        response.setFileName(file.getFileName());
        response.setMode(file.getMode());
        response.setStatus(file.getStatus());
        response.setNodePort(file.getNodePort());
        response.setUserEmail(file.getUserEmail());
        response.setUploadTime(file.getUploadTime());

        return response;

    }

}