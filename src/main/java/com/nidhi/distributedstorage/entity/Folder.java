package com.nidhi.distributedstorage.entity;

import jakarta.persistence.*;

@Entity
@Table(name="folders")
public class Folder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String folderName;

    private String userEmail;

    public Folder(){}

    public Long getId(){ return id; }

    public void setId(Long id){ this.id=id; }

    public String getFolderName(){ return folderName; }

    public void setFolderName(String folderName){ this.folderName=folderName; }

    public String getUserEmail(){ return userEmail; }

    public void setUserEmail(String userEmail){ this.userEmail=userEmail; }

}