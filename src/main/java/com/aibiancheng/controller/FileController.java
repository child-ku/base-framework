package com.aibiancheng.controller;

import com.aibiancheng.aop.log.LogAnnotation;
import com.aibiancheng.aop.log.LogEnum;
import com.aibiancheng.entity.FileEntity;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.model.resp.RespJsonData;
import com.aibiancheng.service.FileService;
import com.aibiancheng.utils.BaseAuthConstant;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;

/**
 * 描述:文件上传下载控制层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/9/10
 */
@RestController
@CrossOrigin
@RequestMapping(value = "/server/file")
public class FileController extends AbstractController {

    @Autowired
    private FileService fileService;

    /**
     * 文件上传
     * @param file 上传的文件
     * @param request HTTP请求
     * @return 上传结果
     */
    @LogAnnotation(module = "文件管理", method = LogEnum.ADD, logDesc = "文件上传")
    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public RespJsonData uploadFile(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        return fileService.uploadFile(file, request);
    }

    /**
     * 文件下载
     * @param fileName 文件名
     * @return 文件下载响应
     */
    @LogAnnotation(module = "文件管理", method = LogEnum.SELECT, logDesc = "文件下载")
    @RequestMapping(value = "/download", method = RequestMethod.GET)
    public ResponseEntity<byte[]> downloadFile(@RequestParam("fileName") String fileName) {
        try {
            // 根据文件名查询文件信息
            FileEntity fileEntity = fileService.downloadFile(fileName);
            if (fileEntity == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            // 创建文件对象
            File file = new File(fileEntity.getFilePath());
            // 检查文件是否存在
            if (!file.exists()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            // 设置文件名编码，解决中文乱码问题
            String encodedFileName = new String(fileEntity.getOriginalFileName().getBytes("UTF-8"), "ISO-8859-1");
            headers.setContentDispositionFormData("attachment", encodedFileName);
            // 设置内容类型
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

            // 读取文件内容
            byte[] fileBytes = FileUtils.readFileToByteArray(file);

            // 返回响应
            return new ResponseEntity<>(fileBytes, headers, HttpStatus.OK);
        } catch (IOException e) {
            logger.error("文件下载失败：" + e.getMessage(), e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
