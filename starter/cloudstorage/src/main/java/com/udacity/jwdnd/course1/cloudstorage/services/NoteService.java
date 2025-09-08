package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mappers.NoteMapper;
import com.udacity.jwdnd.course1.cloudstorage.models.Note;

@Service
public class NoteService {

    private final NoteMapper noteMapper;

    public NoteService(
        NoteMapper noteMapper
    ){
        this.noteMapper = noteMapper;
    }

    public List<Note> getNotes(int userId){
        return noteMapper.getNotes(userId);
    }

    public int createNote(Note note, int userId){

        Note insertedNote = new Note();
        insertedNote.setUserId(userId);
        insertedNote.setNoteTitle(note.getNoteTitle());
        insertedNote.setNoteDescription(note.getNoteDescription());

        return noteMapper.create(insertedNote);
    }

    public boolean editNote(Note note, int noteId, int userId){

        Note updatedNote = new Note();
        updatedNote.setUserId(userId);
        updatedNote.setNoteId(noteId);
        updatedNote.setNoteDescription(note.getNoteDescription());
        updatedNote.setNoteTitle(note.getNoteTitle());

        return this.noteMapper.updateNote(updatedNote) > 0;
    }

    public boolean deleteNote(int noteId, int userId){
        return this.noteMapper.deleteNote(noteId, userId) > 0;
    }
}
