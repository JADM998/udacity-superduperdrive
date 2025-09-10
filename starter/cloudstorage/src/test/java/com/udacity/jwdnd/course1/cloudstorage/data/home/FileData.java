package com.udacity.jwdnd.course1.cloudstorage.data.home;

import java.util.HashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
public class FileData extends AppData{
    private String filename;

    public static FileData fromMap(Map<String, Object> data){
        return new FileData((String)data.get("filename"));
    }

    public static boolean isMappable(Map<String, Object> map) {
        return map.containsKey("filename");
    }

    public Map<String, Object> asMap(){
        return new HashMap<String, Object>() {{
            put("filename", filename);
        }};
    }

}