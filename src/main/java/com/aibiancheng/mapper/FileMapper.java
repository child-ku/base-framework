package com.aibiancheng.mapper;

import com.aibiancheng.entity.FileEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 描述:文件Mapper接口
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
@Mapper
public interface FileMapper {

    /**
     * 新增文件
     * @param fileEntity 文件实体
     * @return 影响行数
     */
    int addFile(FileEntity fileEntity);

    /**
     * 根据文件id查询文件信息
     * @param id 文件id
     * @return 文件实体
     */
    FileEntity findFileById(@Param("id") Long id);

    /**
     * 根据文件名查询文件信息
     * @param fileName 文件名
     * @return 文件实体
     */
    FileEntity findFileByFileName(@Param("fileName") String fileName);

    /**
     * 查询所有文件信息
     * @return 文件列表
     */
    List<FileEntity> findAllFile();

    /**
     * 根据文件id删除文件
     * @param id 文件id
     * @return 影响行数
     */
    int deleteFileById(@Param("id") Long id);

    /**
     * 更新文件信息
     * @param fileEntity 文件实体
     * @return 影响行数
     */
    int updateFile(FileEntity fileEntity);
}
