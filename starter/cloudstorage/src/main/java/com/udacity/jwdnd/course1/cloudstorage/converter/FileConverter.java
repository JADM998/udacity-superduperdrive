package com.udacity.jwdnd.course1.cloudstorage.converter;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.udacity.jwdnd.course1.cloudstorage.models.File;

@Component
public class FileConverter {

    public File fromMultipartFile(MultipartFile multipartFile) throws IOException {

        File file = new File();

        file.setFileData(multipartFile.getBytes());
        file.setContentType(multipartFile.getContentType());
        file.setFileSize(Long.toString(multipartFile.getSize()));
        file.setFilename(multipartFile.getOriginalFilename());

        return file;
    }

}
