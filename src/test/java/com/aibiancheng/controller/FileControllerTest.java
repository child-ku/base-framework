package com.aibiancheng.controller;

import com.aibiancheng.model.resp.RespJsonData;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/**
 * 文件控制器测试类
 */
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FileControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * 测试文件上传
     * @throws IOException IO异常
     */
    @Test
    public void testUploadFile() throws IOException {
        // 创建测试文件
        File testFile = File.createTempFile("test", ".txt");
        FileOutputStream fos = new FileOutputStream(testFile);
        fos.write("Hello, World!".getBytes());
        fos.close();

        // 上传文件
        String url = "/server/file/upload";

        MultiValueMap<String, Object> parts = new LinkedMultiValueMap<>();
        parts.add("file", new FileSystemResource(testFile));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(parts, headers);

        ResponseEntity<RespJsonData> response = restTemplate.postForEntity(url, requestEntity, RespJsonData.class);

        // 检查响应
        assert response.getStatusCode().is2xxSuccessful();
        assert response.getBody().getResponseCode().equals("200");

        assert response.getBody().getResponseMessage().equals("成功");
        assert response.getBody().getResponseData() != null;

        // 保存文件URL用于下载测试
        String fileUrl = (String) response.getBody().getResponseData();
        System.out.println("上传文件URL：" + fileUrl);

        // 删除测试文件
        testFile.delete();
    }

    /**
     * 测试文件下载
     * @throws IOException IO异常
     */
    @Test
    public void testDownloadFile() throws IOException {
        // 先上传一个文件
        File testFile = File.createTempFile("test", ".txt");
        FileOutputStream fos = new FileOutputStream(testFile);
        fos.write("Hello, World!".getBytes());
        fos.close();

        String uploadUrl = "/server/file/upload";

        MultiValueMap<String, Object> parts = new LinkedMultiValueMap<>();
        parts.add("file", new FileSystemResource(testFile));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(parts, headers);

        ResponseEntity<RespJsonData> uploadResponse = restTemplate.postForEntity(uploadUrl, requestEntity, RespJsonData.class);

        // 检查上传结果
        assert uploadResponse.getStatusCode().is2xxSuccessful();
        assert uploadResponse.getBody().getResponseCode().equals("200");

        // 解析文件URL
        String fileUrl = (String) uploadResponse.getBody().getResponseData();
        String downloadUrl = fileUrl.substring(fileUrl.indexOf("/server/file/download"));

        // 下载文件
        ResponseEntity<byte[]> downloadResponse = restTemplate.getForEntity(downloadUrl, byte[].class);

        // 检查下载结果
        assert downloadResponse.getStatusCode().is2xxSuccessful();
        assert downloadResponse.getBody() != null;
        assert new String(downloadResponse.getBody()).equals("Hello, World!");

        // 保存下载的文件
        File downloadedFile = new File("downloaded_test.txt");
        FileOutputStream downloadFos = new FileOutputStream(downloadedFile);
        downloadFos.write(downloadResponse.getBody());
        downloadFos.close();

        // 删除测试文件
        testFile.delete();
        downloadedFile.delete();
    }
}