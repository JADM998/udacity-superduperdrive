package com.udacity.jwdnd.course1.cloudstorage.converter;

import org.springframework.stereotype.Component;

import com.udacity.jwdnd.course1.cloudstorage.dto.home.CreateNoteDTO;
import com.udacity.jwdnd.course1.cloudstorage.models.Note;

@Component
public class NoteConverter {

    public Note fromCreateNoteDTO(CreateNoteDTO note) {
        
        return new Note(
            0,
            note.getNoteTitle(),
            note.getNoteDescription(),
            0
        );
    }

}
