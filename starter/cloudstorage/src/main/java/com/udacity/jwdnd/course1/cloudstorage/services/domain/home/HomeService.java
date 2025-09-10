package com.udacity.jwdnd.course1.cloudstorage.services.domain.home;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.udacity.jwdnd.course1.cloudstorage.constants.domain.home.ActiveTab;
import com.udacity.jwdnd.course1.cloudstorage.models.Credential;
import com.udacity.jwdnd.course1.cloudstorage.models.File;
import com.udacity.jwdnd.course1.cloudstorage.models.Note;
import com.udacity.jwdnd.course1.cloudstorage.models.User;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;

@Service
public class HomeService {

    private final FileService fileService;
    private final UserService userService;
    private final NoteService noteService;
    private final CredentialService credentialService;

    public HomeService(
        FileService fileService,
        UserService userService,
        NoteService noteService,
        CredentialService credentialService
    ){
        this.fileService = fileService;
        this.userService = userService;
        this.noteService = noteService;
        this.credentialService = credentialService;
    }

    public String withError(String errorMessage, Model model){
        System.err.println(errorMessage);
        model.addAttribute("customError", errorMessage);
        return "result";
    }

    public String withSuccess(Model model) {
        model.addAttribute("successProcessing", model);
        return "result";
    }

    public String withErrorOperation(String errorMessage, Model mode, ActiveTab activeTab){
        System.err.println(errorMessage);
        mode.addAttribute("customError", errorMessage);

        populateHomePage(mode, activeTab);
        return "home";
    }

    public String wtihSuccessOperation(Model model, ActiveTab activeTab){
        model.addAttribute("successMessage", true);
        populateHomePage(model, activeTab);

        return "home";
    }

    public void populateHomePage(Model model, ActiveTab activeTab){
        User user = userService.getCurrentUser();

        List<File> files = fileService.getFilesMetadata(user.getUserId());
        List<Note> notes = noteService.getNotes(user.getUserId());
        List<Credential> credentials = credentialService.getCredentials(user.getUserId());
        model.addAttribute("files", files);
        model.addAttribute("notes", notes);
        model.addAttribute("credentials", credentials);
        model.addAttribute("activeTab", activeTab.toString().toLowerCase());
    }
}
