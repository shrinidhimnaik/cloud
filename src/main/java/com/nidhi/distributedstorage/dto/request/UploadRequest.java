package com.nidhi.distributedstorage.dto.request;

import jakarta.validation.constraints.NotBlank;

public class UploadRequest {

    @NotBlank(message = "Upload mode is required")
    private String mode;

    public UploadRequest() {
    }

    public UploadRequest(String mode) {
        this.mode = mode;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}