package com.aibiancheng.controller;

import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.service.FileService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;

/**
 * 描述:文件管理控制层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
@RestController
@CrossOrigin
@RequestMapping(value = "/server/file")
public class FileController extends AbstractController {

    @Autowired
    private FileService fileService;

    /**
     * 文件上传
     * @param file 文件
     * @return 上传结果
     */
    @RequiresPermissions("sys:file:upload")
    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public RespJson uploadFile(@RequestParam("file") MultipartFile file) {
        return fileService.uploadFile(file, getUserId());
    }

    /**
     * 文件下载
     * @param id 文件id
     * @param response 响应
     * @throws Exception 异常
     */
    @RequiresPermissions("sys:file:download")
    @RequestMapping(value = "/download", method = RequestMethod.GET)
    public void downloadFile(@RequestParam("id") Long id, HttpServletResponse response) throws Exception {
        fileService.downloadFile(id, response);
    }

    /**
     * 根据文件id查询文件信息
     * @param id 文件id
     * @return 文件信息
     */
    @RequiresPermissions("sys:file:detail")
    @RequestMapping(value = "/detail", method = RequestMethod.GET)
    public RespJson getFileDetail(@RequestParam("id") Long id) {
        try {
            return new RespJson("200", "成功", fileService.findFileById(id));
        } catch (Exception e) {
            e.printStackTrace();
            return new RespJson("500", "查询失败");
        }
    }

    /**
     * 查询所有文件信息
     * @return 文件列表
     */
    @RequiresPermissions("sys:file:list")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public RespJson getFileList() {
        try {
            return new RespJson("200", "成功", fileService.findAllFile());
        } catch (Exception e) {
            e.printStackTrace();
            return new RespJson("500", "查询失败");
        }
    }

    /**
     * 根据文件id删除文件
     * @param id 文件id
     * @return 删除结果
     */
    @RequiresPermissions("sys:file:delete")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public RespJson deleteFile(@RequestParam("id") Long id) {
        return fileService.deleteFileById(id);
    }
}
