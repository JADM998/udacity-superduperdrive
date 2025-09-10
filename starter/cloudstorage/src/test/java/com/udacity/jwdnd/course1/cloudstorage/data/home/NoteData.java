package com.udacity.jwdnd.course1.cloudstorage.data.home;

import java.util.HashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
public class NoteData extends AppData {
    private String title;
    private String description;
    
    public static NoteData fromMap(Map<String, Object> map){
        return new NoteData(
            (String)map.get("title"), 
            (String)map.get("description")
        );
    }

    public static boolean isMappable(Map<String, Object> map) {
        return map.containsKey("title") && map.containsKey("description");
    }

    public Map<String, Object> asMap(){
        return new HashMap<String, Object>() {{
            put("title", title);
            put("description", description);
        }};
    }
}
