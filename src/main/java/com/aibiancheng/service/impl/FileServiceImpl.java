package com.aibiancheng.service.impl;

import com.aibiancheng.entity.FileEntity;
import com.aibiancheng.entity.UserEntity;
import com.aibiancheng.mapper.FileMapper;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.model.resp.RespJsonData;
import com.aibiancheng.service.FileService;
import com.aibiancheng.utils.BaseAuthConstant;
import com.aibiancheng.utils.basic.ObjectUtil;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 描述:文件服务实现层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/9/10
 */
@Service
public class FileServiceImpl implements FileService {

    private static final Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);

    // 文件上传路径
    private static final String UPLOAD_PATH = "g:\\child\\trae\\repo\\swan-1209\\after-base-framework\\upload\\";

    @Autowired
    private FileMapper fileMapper;

    @Autowired
    private HttpServletRequest request;

    @Override
    public RespJsonData uploadFile(MultipartFile file, HttpServletRequest request) {
        try {
            // 检查文件是否为空
            if (file.isEmpty()) {
                return new RespJsonData(null, BaseAuthConstant.responseCode.FAIL_CODE, "文件为空，请重新上传");
            }

            // 获取文件原始名称
            String originalFilename = file.getOriginalFilename();
            // 获取文件扩展名
            String extension = FilenameUtils.getExtension(originalFilename);
            // 生成唯一文件名
            String fileName = UUID.randomUUID().toString() + "." + extension;
            // 创建文件保存路径
            File destFile = new File(UPLOAD_PATH + fileName);
            // 确保目录存在
            FileUtils.forceMkdir(destFile.getParentFile());
            // 保存文件
            file.transferTo(destFile);

            // 获取当前登录用户信息
            UserEntity user = (UserEntity) request.getSession().getAttribute("user");
            Long uploadUserId = null;
            String uploadUserName = null;
            if (user != null) {
                uploadUserId = user.getId();
                uploadUserName = user.getUserName();
            }

            // 封装文件信息
            FileEntity fileEntity = new FileEntity();
            fileEntity.setFileName(fileName);
            fileEntity.setOriginalFileName(originalFilename);
            fileEntity.setFileSize(file.getSize());
            fileEntity.setFileType(file.getContentType());
            fileEntity.setFilePath(destFile.getAbsolutePath());
            // 设置文件访问路径
            String fileUrl = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/server/file/download?fileName=" + fileName;
            fileEntity.setFileUrl(fileUrl);
            fileEntity.setUploadUserId(uploadUserId);
            fileEntity.setUploadUserName(uploadUserName);
            fileEntity.setUploadTime(new Date());
            fileEntity.setStatus((byte) 1); // 1表示正常

            // 插入文件信息到数据库
            int result = fileMapper.insertFileInfo(fileEntity);
            if (result > 0) {
                return new RespJsonData(fileUrl, BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
            } else {
                // 如果数据库插入失败，删除已上传的文件
                FileUtils.forceDelete(destFile);
                return new RespJsonData(null, BaseAuthConstant.responseCode.FAIL_CODE, "文件信息保存失败，请联系管理员");
            }
        } catch (IOException e) {
            logger.error("文件上传失败：" + e.getMessage(), e);
            return new RespJsonData(null, BaseAuthConstant.responseCode.FAIL_CODE, "文件上传失败，请联系管理员");
        }
    }

    @Override
    public FileEntity downloadFile(String fileName) {
        // 根据文件名查询文件信息
        FileEntity fileEntity = fileMapper.getFileInfoByFileName(fileName);
        if (ObjectUtil.isNullOrEmpty(fileEntity)) {
            return null;
        }

        // 检查文件是否存在
        File file = new File(fileEntity.getFilePath());
        if (!file.exists()) {
            return null;
        }

        return fileEntity;
    }

    @Override
    public RespJsonData getFileInfoById(Long fileId) {
        // 根据文件ID查询文件信息
        FileEntity fileEntity = fileMapper.getFileInfoById(fileId);
        if (ObjectUtil.isNullOrEmpty(fileEntity)) {
            return new RespJsonData(null, BaseAuthConstant.responseCode.FAIL_CODE, "文件不存在");
        }

        return new RespJsonData(fileEntity, BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
    }

    @Override
    public RespJsonData getAllFileInfo() {
        // 查询所有文件信息
        List<FileEntity> fileEntityList = fileMapper.getAllFileInfo();
        if (ObjectUtil.isNullOrEmpty(fileEntityList)) {
            return new RespJsonData(null, BaseAuthConstant.responseCode.FAIL_CODE, "没有找到文件信息");
        }

        return new RespJsonData(fileEntityList, BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
    }

    @Override
    public RespJson deleteFileInfoById(Long fileId) {
        // 根据文件ID查询文件信息
        FileEntity fileEntity = fileMapper.getFileInfoById(fileId);
        if (ObjectUtil.isNullOrEmpty(fileEntity)) {
            return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, "文件不存在");
        }

        // 删除数据库中的文件信息
        int result = fileMapper.deleteFileInfoById(fileId);
        if (result > 0) {
            // 删除文件系统中的文件
            File file = new File(fileEntity.getFilePath());
            try {
                FileUtils.forceDelete(file);
            } catch (IOException e) {
                logger.error("文件删除失败：" + e.getMessage(), e);
                return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, "文件删除失败，请联系管理员");
            }

            return new RespJson(BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
        } else {
            return new RespJson(BaseAuthConstant.responseCode.FAIL_CODE, "文件信息删除失败，请联系管理员");
        }
    }
}
