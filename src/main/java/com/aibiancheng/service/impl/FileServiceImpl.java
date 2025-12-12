package com.aibiancheng.service.impl;

import com.aibiancheng.entity.FileEntity;
import com.aibiancheng.mapper.FileMapper;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.service.FileService;
import com.aibiancheng.utils.BaseAuthConstant;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.Date;
import java.util.List;

/**
 * 描述:文件Service实现类
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileMapper fileMapper;

    /**
     * 文件上传路径
     */
    private static final String UPLOAD_PATH = "D:/upload/";

    /**
     * 文件上传
     * @param file 文件
     * @param userId 上传人id
     * @return 上传结果
     */
    @Override
    public RespJson uploadFile(MultipartFile file, Long userId) {
        try {
            // 检查文件是否为空
            if (file.isEmpty()) {
                return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, BaseAuthConstant.responseMessage.PARAMS_IS_EMPTY);
            }

            // 获取文件名
            String fileName = file.getOriginalFilename();

            // 获取文件后缀
            String fileSuffix = FilenameUtils.getExtension(fileName);

            // 获取文件大小
            Long fileSize = file.getSize();

            // 获取文件类型
            String fileType = file.getContentType();

            // 生成文件md5值
            String md5 = DigestUtils.md5DigestAsHex(file.getInputStream());

            // 检查文件是否已存在
            FileEntity existFile = fileMapper.findFileByFileName(fileName);
            if (existFile != null) {
                return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, "文件已存在");
            }

            // 创建文件保存目录
            File uploadDir = new File(UPLOAD_PATH);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // 保存文件
            File saveFile = new File(UPLOAD_PATH + fileName);
            file.transferTo(saveFile);

            // 保存文件信息到数据库
            FileEntity fileEntity = new FileEntity();
            fileEntity.setFileName(fileName);
            fileEntity.setFilePath(UPLOAD_PATH + fileName);
            fileEntity.setFileSize(fileSize);
            fileEntity.setFileType(fileType);
            fileEntity.setFileSuffix(fileSuffix);
            fileEntity.setUploadUserId(userId);
            fileEntity.setUploadTime(new Date());
            fileEntity.setStatus((byte) 1);
            fileEntity.setMd5(md5);

            fileMapper.addFile(fileEntity);

            return new RespJson(BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, BaseAuthConstant.responseMessage.FAIL_MESSAGE);
        }
    }

    /**
     * 文件下载
     * @param id 文件id
     * @param response 响应
     * @throws Exception 异常
     */
    @Override
    public void downloadFile(Long id, HttpServletResponse response) throws Exception {
        // 根据文件id查询文件信息
        FileEntity fileEntity = fileMapper.findFileById(id);
        if (fileEntity == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "文件不存在");
            return;
        }

        // 设置响应头
        response.setContentType(fileEntity.getFileType());
        response.setContentLength(fileEntity.getFileSize().intValue());
        response.setHeader("Content-Disposition", "attachment; filename=" + fileEntity.getFileName());

        // 读取文件并写入响应流
        File file = new File(fileEntity.getFilePath());
        FileInputStream fis = new FileInputStream(file);
        OutputStream os = response.getOutputStream();

        byte[] buffer = new byte[1024];
        int len;
        while ((len = fis.read(buffer)) != -1) {
            os.write(buffer, 0, len);
        }

        fis.close();
        os.close();
    }

    /**
     * 根据文件id查询文件信息
     * @param id 文件id
     * @return 文件实体
     */
    @Override
    public FileEntity findFileById(Long id) {
        return fileMapper.findFileById(id);
    }

    /**
     * 查询所有文件信息
     * @return 文件列表
     */
    @Override
    public List<FileEntity> findAllFile() {
        return fileMapper.findAllFile();
    }

    /**
     * 根据文件id删除文件
     * @param id 文件id
     * @return 删除结果
     */
    @Override
    public RespJson deleteFileById(Long id) {
        try {
            // 根据文件id查询文件信息
            FileEntity fileEntity = fileMapper.findFileById(id);
            if (fileEntity == null) {
                return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, "文件不存在");
            }

            // 删除文件
            File file = new File(fileEntity.getFilePath());
            if (file.exists()) {
                file.delete();
            }

            // 删除数据库中的文件信息
            fileMapper.deleteFileById(id);

            return new RespJson(BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, BaseAuthConstant.responseMessage.FAIL_MESSAGE);
        }
    }
}
