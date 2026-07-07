package com.nidhi.distributedstorage.mapper;

import com.nidhi.distributedstorage.dto.response.FolderResponse;
import com.nidhi.distributedstorage.entity.Folder;
import org.springframework.stereotype.Component;

@Component
public class FolderMapper {

    public FolderResponse toResponse(Folder folder){

        if(folder==null){
            return null;
        }

        FolderResponse response=new FolderResponse();

        response.setId(folder.getId());
        response.setFolderName(folder.getFolderName());
        response.setUserEmail(folder.getUserEmail());

        return response;

    }

}