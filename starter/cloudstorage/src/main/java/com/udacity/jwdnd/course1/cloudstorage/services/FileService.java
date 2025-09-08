package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mappers.FileMapper;
import com.udacity.jwdnd.course1.cloudstorage.models.File;

@Service
public class FileService {
    private final FileMapper fileMapper;

    public FileService(
        FileMapper fileMapper
    ){
        this.fileMapper = fileMapper;
    }

    public boolean filenameIsAvailable(String filename, int userId){
        File file = fileMapper.getFileMetadata(filename, userId);
        return Objects.isNull(file);
    }

    public int createFile(File file, int userId){
        if(userId <= 0 || Objects.isNull(file)) return 0;

        File insertedFile = new File(
            0, file.getFilename(), file.getContentType(), 
            file.getFileSize(), userId, file.getFileData()
        );
        return fileMapper.insert(insertedFile);
    }

    public List<File> getFilesMetadata(int userId){
        return fileMapper.getFilesMetadata(userId);
    }

    public File getFileData(int fileId, int userId){
        return fileMapper.getFileData(fileId, userId);
    }

    public boolean deleteFile(int fileId, int userId){
        return fileMapper.delete(fileId, userId) > 0;
    }
}
