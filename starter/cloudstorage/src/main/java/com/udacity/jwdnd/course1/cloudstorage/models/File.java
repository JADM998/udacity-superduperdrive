package com.udacity.jwdnd.course1.cloudstorage.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class File {

    private int fileId;
    private String filename;
    private String contentType;
    private String fileSize;
    private int userId;
    private byte[] fileData;

    @Override
    public String toString(){
        return "[File] name=" + this.filename
        + ", fileId=" + this.fileId
        + ", contentType=" + this.contentType
        + ", fileSize=" + this.fileSize
        + ", userId=" + this.userId;
    }
}
