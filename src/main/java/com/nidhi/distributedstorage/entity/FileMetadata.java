package com.nidhi.distributedstorage.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="file_metadata")
public class FileMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String fileName;

    @Column(nullable=false)
    private String originalName;

    @Column(nullable=false)
    private Long fileSize;

    @Column(nullable=false)
    private String contentType;

    @Column(nullable=false)
    private String mode;

    @Column(nullable=false)
    private String status;

    @Column(nullable=false)
    private Integer nodePort;

    @Column(nullable=false)
    private String userEmail;

    private LocalDateTime uploadTime;

    @Column(nullable=false)
    private boolean deleted=false;

    private LocalDateTime deletedAt;

    private String deletedBy;

    @PrePersist
    public void create(){
        uploadTime=LocalDateTime.now();
    }

    public FileMetadata(){}

    public FileMetadata(
            String fileName,
            Integer nodePort,
            String status,
            String mode,
            String userEmail
    ){
        this.fileName=fileName;
        this.originalName=fileName;
        this.fileSize=0L;
        this.contentType="application/octet-stream";
        this.nodePort=nodePort;
        this.status=status;
        this.mode=mode;
        this.userEmail=userEmail;
    }

    public Long getId(){ return id; }

    public void setId(Long id){ this.id=id; }

    public String getFileName(){ return fileName; }

    public void setFileName(String fileName){ this.fileName=fileName; }

    public String getOriginalName(){ return originalName; }

    public void setOriginalName(String originalName){ this.originalName=originalName; }

    public Long getFileSize(){ return fileSize; }

    public void setFileSize(Long fileSize){ this.fileSize=fileSize; }

    public String getContentType(){ return contentType; }

    public void setContentType(String contentType){ this.contentType=contentType; }

    public String getMode(){ return mode; }

    public void setMode(String mode){ this.mode=mode; }

    public String getStatus(){ return status; }

    public void setStatus(String status){ this.status=status; }

    public Integer getNodePort(){ return nodePort; }

    public void setNodePort(Integer nodePort){ this.nodePort=nodePort; }

    public String getUserEmail(){ return userEmail; }

    public void setUserEmail(String userEmail){ this.userEmail=userEmail; }

    public LocalDateTime getUploadTime(){ return uploadTime; }

    public boolean isDeleted(){ return deleted; }

    public void setDeleted(boolean deleted){ this.deleted=deleted; }

    public LocalDateTime getDeletedAt(){ return deletedAt; }

    public void setDeletedAt(LocalDateTime deletedAt){ this.deletedAt=deletedAt; }

    public String getDeletedBy(){ return deletedBy; }

    public void setDeletedBy(String deletedBy){ this.deletedBy=deletedBy; }

}