package com.udacity.jwdnd.course1.cloudstorage.dto.home;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateNoteDTO {
    private String noteId;
    private String noteDescription;
    private String noteTitle;
}
