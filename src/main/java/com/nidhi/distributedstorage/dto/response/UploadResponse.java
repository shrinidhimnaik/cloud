package com.nidhi.distributedstorage.dto.response;

import java.time.LocalDateTime;

public class UploadResponse {

    private String fileName;

    private String status;

    private String mode;

    private int nodePort;

    private String uploadedBy;

    private LocalDateTime uploadTime;

    public UploadResponse() {
    }

    public UploadResponse(
            String fileName,
            String status,
            String mode,
            int nodePort,
            String uploadedBy,
            LocalDateTime uploadTime
    ) {
        this.fileName = fileName;
        this.status = status;
        this.mode = mode;
        this.nodePort = nodePort;
        this.uploadedBy = uploadedBy;
        this.uploadTime = uploadTime;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public int getNodePort() {
        return nodePort;
    }

    public void setNodePort(int nodePort) {
        this.nodePort = nodePort;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public LocalDateTime getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(LocalDateTime uploadTime) {
        this.uploadTime = uploadTime;
    }
}