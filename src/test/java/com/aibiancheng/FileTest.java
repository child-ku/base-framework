package com.aibiancheng;

import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.service.FileService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * 描述:文件上传下载测试用例
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = AiBianChengBaseAuthApplication.class)
public class FileTest {

    @Autowired
    private FileService fileService;

    /**
     * 测试文件上传
     * @throws IOException 异常
     */
    @Test
    public void testUploadFile() throws IOException {
        // 创建测试文件
        File file = new File("D:/test.txt");
        FileInputStream fis = new FileInputStream(file);
        MultipartFile multipartFile = new MockMultipartFile("test.txt", "test.txt", "text/plain", fis);

        // 调用文件上传接口
        RespJson result = fileService.uploadFile(multipartFile, 1L);
        System.out.println("文件上传结果: " + result.getResponseMessage());
    }

    /**
     * 测试文件下载
     * @throws Exception 异常
     */
    @Test
    public void testDownloadFile() throws Exception {
        // 调用文件下载接口
        fileService.downloadFile(1L, null);
        System.out.println("文件下载成功");
    }

    /**
     * 测试查询文件信息
     */
    @Test
    public void testGetFileDetail() {
        // 调用查询文件信息接口
        RespJson result = new RespJson("200", "成功", fileService.findFileById(1L));
        System.out.println("文件信息: " + result.getData());
    }

    /**
     * 测试查询所有文件信息
     */
    @Test
    public void testGetFileList() {
        // 调用查询所有文件信息接口
        RespJson result = new RespJson("200", "成功", fileService.findAllFile());
        System.out.println("文件列表: " + result.getData());
    }

    /**
     * 测试删除文件
     */
    @Test
    public void testDeleteFile() {
        // 调用删除文件接口
        RespJson result = fileService.deleteFileById(1L);
        System.out.println("文件删除结果: " + result.getResponseMessage());
    }
}
