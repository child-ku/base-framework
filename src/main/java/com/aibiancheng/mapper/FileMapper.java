package com.aibiancheng.mapper;

import com.aibiancheng.entity.FileEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 描述:文件数据访问层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/9/10
 */
@Mapper
public interface FileMapper {

    /**
     * 插入文件信息
     * @param fileEntity 文件信息
     * @return 插入结果
     */
    @Insert("INSERT INTO file_info (file_name, original_file_name, file_size, file_type, file_path, file_url, upload_user_id, upload_user_name, upload_time, status) VALUES (#{fileName}, #{originalFileName}, #{fileSize}, #{fileType}, #{filePath}, #{fileUrl}, #{uploadUserId}, #{uploadUserName}, #{uploadTime}, #{status})")
    int insertFileInfo(FileEntity fileEntity);

    /**
     * 根据文件名查询文件信息
     * @param fileName 文件名
     * @return 文件信息
     */
    @Select("SELECT * FROM file_info WHERE file_name = #{fileName}")
    FileEntity getFileInfoByFileName(String fileName);

    /**
     * 根据文件ID查询文件信息
     * @param fileId 文件ID
     * @return 文件信息
     */
    @Select("SELECT * FROM file_info WHERE id = #{fileId}")
    FileEntity getFileInfoById(Long fileId);

    /**
     * 查询所有文件信息
     * @return 文件信息列表
     */
    @Select("SELECT * FROM file_info")
    List<FileEntity> getAllFileInfo();

    /**
     * 根据文件ID删除文件信息
     * @param fileId 文件ID
     * @return 删除结果
     */
    @Insert("DELETE FROM file_info WHERE id = #{fileId}")
    int deleteFileInfoById(Long fileId);
}
