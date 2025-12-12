package com.aibiancheng.controller;

import com.aibiancheng.aop.log.LogAnnotation;
import com.aibiancheng.aop.log.LogEnum;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.service.OrganizationUserService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 描述:组织用户关联控制器
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/7/23
 */
@RestController
@CrossOrigin
@RequestMapping(value = "/server/organization/user")
public class OrganizationUserController extends AbstractController {

    @Autowired
    private OrganizationUserService organizationUserService;

    /**
     * 绑定组织和用户
     * @param organizationId 组织ID
     * @param userId 用户ID
     * @return
     */
    @LogAnnotation(module = "组织用户关联", method = LogEnum.ADD, logDesc = "绑定组织和用户")
    @RequiresPermissions("sys:organization:user:bind")
    @RequestMapping(value = "/bind", method = RequestMethod.POST)
    public RespJson bindOrganizationUser(@RequestParam Long organizationId, @RequestParam Long userId) {
        return organizationUserService.bindOrganizationUser(organizationId, userId);
    }

    /**
     * 解绑组织和用户
     * @param organizationId 组织ID
     * @param userId 用户ID
     * @return
     */
    @LogAnnotation(module = "组织用户关联", method = LogEnum.DEL, logDesc = "解绑组织和用户")
    @RequiresPermissions("sys:organization:user:unbind")
    @RequestMapping(value = "/unbind", method = RequestMethod.POST)
    public RespJson unbindOrganizationUser(@RequestParam Long organizationId, @RequestParam Long userId) {
        return organizationUserService.unbindOrganizationUser(organizationId, userId);
    }

    /**
     * 根据用户ID查询组织ID
     * @param userId 用户ID
     * @return
     */
    @LogAnnotation(module = "组织用户关联", method = LogEnum.SELECT, logDesc = "根据用户ID查询组织ID")
    @RequiresPermissions("sys:organization:user:find")
    @RequestMapping(value = "/findOrganizationIdByUserId", method = RequestMethod.GET)
    public RespJson findOrganizationIdByUserId(@RequestParam Long userId) {
        Long organizationId = organizationUserService.findOrganizationIdByUserId(userId);
        return new RespJson(organizationId, "success");
    }

    /**
     * 根据组织ID查询用户ID列表
     * @param organizationId 组织ID
     * @return
     */
    @LogAnnotation(module = "组织用户关联", method = LogEnum.SELECT, logDesc = "根据组织ID查询用户ID列表")
    @RequiresPermissions("sys:organization:user:list")
    @RequestMapping(value = "/findUserIdListByOrganizationId", method = RequestMethod.GET)
    public RespJson findUserIdListByOrganizationId(@RequestParam Long organizationId) {
        return organizationUserService.findUserIdListByOrganizationId(organizationId);
    }

}