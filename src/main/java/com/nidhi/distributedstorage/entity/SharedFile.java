package com.nidhi.distributedstorage.entity;

import jakarta.persistence.*;

@Entity
@Table(name="shared_files")
public class SharedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String ownerEmail;

    private String sharedWith;

    private String permission;

    public SharedFile(){}

    public Long getId(){ return id; }

    public void setId(Long id){ this.id=id; }

    public String getFileName(){ return fileName; }

    public void setFileName(String fileName){ this.fileName=fileName; }

    public String getOwnerEmail(){ return ownerEmail; }

    public void setOwnerEmail(String ownerEmail){ this.ownerEmail=ownerEmail; }

    public String getSharedWith(){ return sharedWith; }

    public void setSharedWith(String sharedWith){ this.sharedWith=sharedWith; }

    public String getPermission(){ return permission; }

    public void setPermission(String permission){ this.permission=permission; }

}