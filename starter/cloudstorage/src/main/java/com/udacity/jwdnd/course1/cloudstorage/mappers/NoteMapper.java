package com.udacity.jwdnd.course1.cloudstorage.mappers;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;

import com.udacity.jwdnd.course1.cloudstorage.models.Note;

@Mapper
public interface NoteMapper {

    @Insert("INSERT INTO NOTES (noteTitle, noteDescription, userId) VALUES(#{noteTitle}, #{noteDescription}, #{userId})")
    @SelectKey(statement = "SELECT notes_noteid_seq.last_value FROM notes_noteid_seq", before = false, resultType = Integer.class, keyProperty = "noteId")
    public int create(Note note);

    @Select("SELECT * FROM NOTES where userid=#{userId}")
    public List<Note> getNotes(int userId);

    @Delete("DELETE FROM NOTES where userId = #{userId} AND noteId = #{noteId}")
    public int deleteNote(int noteId, int userId);

    @Update("UPDATE NOTES SET notetitle=#{noteTitle}, notedescription=#{noteDescription} WHERE noteid=#{noteId} AND userid=#{userId}")
    public int updateNote(Note note);
}
