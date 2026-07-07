package com.nidhi.distributedstorage.dto.response;

public class FolderResponse {

    private Long id;

    private String folderName;

    private String userEmail;

    public FolderResponse() {
    }

    public FolderResponse(Long id,
                          String folderName,
                          String userEmail) {
        this.id = id;
        this.folderName = folderName;
        this.userEmail = userEmail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFolderName() {
        return folderName;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}