package com.udacity.jwdnd.course1.cloudstorage.controllers.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.udacity.jwdnd.course1.cloudstorage.constants.domain.home.ActiveTab;
import com.udacity.jwdnd.course1.cloudstorage.converter.NoteConverter;
import com.udacity.jwdnd.course1.cloudstorage.dto.home.CreateNoteDTO;
import com.udacity.jwdnd.course1.cloudstorage.models.Note;
import com.udacity.jwdnd.course1.cloudstorage.models.User;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import com.udacity.jwdnd.course1.cloudstorage.services.domain.home.HomeService;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/home/notes")
public class HomeNotesController {

    private final HomeService homeService;
    private final NoteConverter noteConverter;
    private final NoteService noteService;
    private final UserService userService;

    public HomeNotesController(
        HomeService homeService,
        NoteConverter noteConverter,
        NoteService noteService,
        UserService userService
    ){
        this.homeService = homeService;
        this.noteConverter = noteConverter;
        this.noteService = noteService;
        this.userService = userService;
    }

    @PostMapping("/{noteId}")
    public String editNote(@ModelAttribute Note note, @RequestParam String noteId, Model model) {
        System.out.println("Endpoint /home/notes/{noteId} reached");
        int noteIdNumeric = Integer.valueOf(noteId);

        User user = userService.getCurrentUser();
        if(!noteService.editNote(note, noteIdNumeric, user.getUserId())){
            return homeService.withErrorOperation("Note could not be edited", model, ActiveTab.NOTES);
        }

        return homeService.wtihSuccessOperation(model, ActiveTab.NOTES);
    }
    
    @PostMapping
    public String createNote(@ModelAttribute CreateNoteDTO inputNote, Model model) {
        System.out.println("POST /home/notes reached");
        if(inputNote.getNoteDescription().isEmpty() || inputNote.getNoteTitle().isEmpty()){
            return homeService.withErrorOperation("Cannot create notes with empty title or description", model, ActiveTab.NOTES);
        }
        
        Note note = noteConverter.fromCreateNoteDTO(inputNote);
        User user = userService.getCurrentUser();

        int noteId = noteService.createNote(note, user.getUserId());
        if(noteId <= 0){
            return homeService.withErrorOperation("Note could not be created", model, ActiveTab.NOTES);
        }

        return homeService.wtihSuccessOperation(model, ActiveTab.NOTES);
    }
    
    @GetMapping("/delete/{noteId}")
    public String deleteNote(@PathVariable String noteId, Model model) {
        System.out.println("Endpoint /home/notes/delete/{noteId} reached");

        int noteIdNumeric = Integer.parseInt(noteId);
        User user = userService.getCurrentUser();
        if(!noteService.deleteNote(noteIdNumeric, user.getUserId())){
            return homeService.withErrorOperation("Couldn't delete note", model, ActiveTab.NOTES);
        }

        return homeService.wtihSuccessOperation(model, ActiveTab.NOTES);
    }
    
}
