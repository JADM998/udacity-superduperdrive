package com.udacity.jwdnd.course1.cloudstorage.mappers;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;

import com.udacity.jwdnd.course1.cloudstorage.models.File;

@Mapper
public interface FileMapper {

    @Select("SELECT filename, contenttype, userid, filesize, fileid FROM FILES WHERE userId = #{userId} and filename = #{filename}")
    public File getFileMetadata(String filename, int userId);

    @Select("SELECT * FROM FILES WHERE fileid = #{fileId} AND userid = #{userId}")
    public File getFileData(int fileId, int userId);

    @Select("SELECT filename, contenttype, userid, filesize, fileid FROM FILES WHERE userId = #{userId}")
    public List<File> getFilesMetadata(int userId);
    
    @Insert("INSERT INTO FILES (filename, contenttype, filesize, userid, filedata) VALUES (#{filename}, #{contentType}, #{fileSize}, #{userId}, #{fileData})")
    @SelectKey(statement = "SELECT files_fileid_seq.last_value FROM files_fileid_seq", keyProperty = "fileId", resultType = Integer.class, before = false)
    public int insert(File file);
    
    @Delete("DELETE FROM FILES where fileId = #{fileId} AND userId = #{userId}")
    public int delete(int fileId, int userId);

}
