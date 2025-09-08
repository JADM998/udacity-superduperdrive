package com.udacity.jwdnd.course1.cloudstorage.controllers.home;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.udacity.jwdnd.course1.cloudstorage.constants.domain.home.ActiveTab;
import com.udacity.jwdnd.course1.cloudstorage.converter.FileConverter;
import com.udacity.jwdnd.course1.cloudstorage.models.File;
import com.udacity.jwdnd.course1.cloudstorage.models.User;
import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import com.udacity.jwdnd.course1.cloudstorage.services.domain.home.HomeService;

@Controller
@RequestMapping("/home/files")
public class HomeFilesController {

    private final UserService userService;
    private final FileService fileService;
    private final FileConverter fileConverter;
    private final HomeService homeService;

    public HomeFilesController(
        UserService userService,
        FileService fileService,
        FileConverter fileConverter,
        HomeService homeControllerService
    ){
        this.userService = userService;
        this.fileService = fileService;
        this.fileConverter = fileConverter;
        this.homeService = homeControllerService;
    }

    //The idea of returning a ResponseEntity<InputStreamResource> was obtained from
    //https://www.baeldung.com/spring-controller-return-image-file (Section 6)
    @GetMapping("/{fileId}")
    public ResponseEntity<InputStreamResource> getMethodName(@PathVariable String fileId) {
        System.out.println("Endpioint /file/{fileId} reached");
        int fileIdNumeric = Integer.valueOf(fileId);
        System.out.println("Received fileId: "+fileIdNumeric);
        
        System.out.println("Retrieving user");
        User user = userService.getCurrentUser();
        System.out.println("Retireving file");
        File file = fileService.getFileData(fileIdNumeric, user.getUserId());
        System.out.println("File succesfully retrieved");

        System.out.println("Retrieving MediaType");
        var mediaType = MediaType.valueOf(file.getContentType());
        System.out.println("MediaType was: " + mediaType);
        var fileStream = new InputStreamResource(
            new ByteArrayInputStream(file.getFileData()));

        return ResponseEntity.ok()
            .contentType(mediaType)
            .body(fileStream);
    }

    @PostMapping
    public String uploadFile(@RequestParam(required = false) MultipartFile fileUpload, Model model) {
        if (Objects.isNull(fileUpload) || fileUpload.getSize() == 0) {
            return homeService.withError("File did not contain data", model);
        }
        if (fileUpload.getOriginalFilename().equals("")) {
            return homeService.withError("Filename cannot be empty", model);
        }

        File file;
        try {
            file = fileConverter.fromMultipartFile(fileUpload);
        } catch (IOException exception) {
            return homeService.withError("File was not parseable", model);
        } catch (Throwable exception) {
            return homeService.withError("internal server error with file processing", model);
        }

        User user = userService.getCurrentUser();
        if (!fileService.filenameIsAvailable(fileUpload.getOriginalFilename(), user.getUserId())) {
            return homeService.withError("Filename is already taken for your account", model);
        }

        int fileId = fileService.createFile(file, user.getUserId());
        if (fileId <= 0) {
            return homeService.withError("File was not created due to a Database error", model);
        }

        return homeService.withSuccess(model);
    }

    @GetMapping("/delete/{fileId}")
    public String deleteFile(@PathVariable String fileId, Model model){
        int fileIdNumeric = Integer.valueOf(fileId);

        User user = userService.getCurrentUser();
        if(!fileService.deleteFile(fileIdNumeric, user.getUserId())){
            return homeService.withError("The file could not be deleted, maybe you don't have permissions or it doesn't exists", model);
        }

        homeService.populateHomePage(model, ActiveTab.FILES);

        return "home";
    }
}
