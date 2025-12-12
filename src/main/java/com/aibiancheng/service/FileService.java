package com.aibiancheng.service;

import com.aibiancheng.entity.FileEntity;
import com.aibiancheng.model.resp.RespJson;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 描述:文件Service接口
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
public interface FileService {

    /**
     * 文件上传
     * @param file 文件
     * @param userId 上传人id
     * @return 上传结果
     */
    RespJson uploadFile(MultipartFile file, Long userId);

    /**
     * 文件下载
     * @param id 文件id
     * @param response 响应
     * @throws Exception 异常
     */
    void downloadFile(Long id, HttpServletResponse response) throws Exception;

    /**
     * 根据文件id查询文件信息
     * @param id 文件id
     * @return 文件实体
     */
    FileEntity findFileById(Long id);

    /**
     * 查询所有文件信息
     * @return 文件列表
     */
    List<FileEntity> findAllFile();

    /**
     * 根据文件id删除文件
     * @param id 文件id
     * @return 删除结果
     */
    RespJson deleteFileById(Long id);
}
