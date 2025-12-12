package com.aibiancheng.service;

import com.aibiancheng.entity.FileEntity;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.model.resp.RespJsonData;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

/**
 * 描述:文件服务层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/9/10
 */
public interface FileService {

    /**
     * 文件上传
     * @param file 上传的文件
     * @param request HTTP请求
     * @return 上传结果
     */
    RespJsonData uploadFile(MultipartFile file, HttpServletRequest request);

    /**
     * 文件下载
     * @param fileName 文件名
     * @return 文件信息
     */
    FileEntity downloadFile(String fileName);

    /**
     * 根据文件ID查询文件信息
     * @param fileId 文件ID
     * @return 文件信息
     */
    RespJsonData getFileInfoById(Long fileId);

    /**
     * 查询所有文件信息
     * @return 文件信息列表
     */
    RespJsonData getAllFileInfo();

    /**
     * 根据文件ID删除文件信息
     * @param fileId 文件ID
     * @return 删除结果
     */
    RespJson deleteFileInfoById(Long fileId);
}
