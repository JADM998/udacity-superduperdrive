package com.udacity.jwdnd.course1.cloudstorage.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Note {

    private int noteId;
    private String noteTitle;
    private String noteDescription;
    private int userId;

    @Override
    public String toString(){
        StringBuilder descriptionBuilder = new StringBuilder();
        if(noteDescription != null){
            if(noteDescription.length() > 30){
                descriptionBuilder.append(noteDescription.substring(0, 30));
                descriptionBuilder.append("...");
            }else{
                descriptionBuilder.append(noteDescription);
            }
        }
        
        return "[Note] noteId=" + noteId
        + ", userId=" + userId
        + ", noteTitle=" + noteTitle
        + ", noteDescription=" + descriptionBuilder.toString();
    }

}
