package com.aibiancheng.service;

import com.aibiancheng.model.resp.RespJson;

/**
 * 描述:组织用户关联服务
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/7/23
 */
public interface OrganizationUserService {

    /**
     * 绑定组织和用户
     * @param organizationId 组织ID
     * @param userId 用户ID
     * @return
     */
    RespJson bindOrganizationUser(Long organizationId, Long userId);

    /**
     * 解绑组织和用户
     * @param organizationId 组织ID
     * @param userId 用户ID
     * @return
     */
    RespJson unbindOrganizationUser(Long organizationId, Long userId);

    /**
     * 根据用户ID查询组织ID
     * @param userId 用户ID
     * @return
     */
    Long findOrganizationIdByUserId(Long userId);

    /**
     * 根据组织ID查询用户ID列表
     * @param organizationId 组织ID
     * @return
     */
    RespJson findUserIdListByOrganizationId(Long organizationId);

}