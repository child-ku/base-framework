package com.aibiancheng.mapper;

import com.aibiancheng.entity.OrganizationUserEntity;

import java.util.List;

/**
 * 描述:组织用户mapper
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
public interface OrganizationUserMapper {

    /**
     * 插入组织用户关联
     * @param organizationUserEntity 组织用户关联实体
     */
    void insert(OrganizationUserEntity organizationUserEntity);

    /**
     * 根据组织ID和用户ID删除关联
     * @param organizationId 组织ID
     * @param userId 用户ID
     */
    void deleteByOrganizationIdAndUserId(Long organizationId, Long userId);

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
    List<Long> findUserIdListByOrganizationId(Long organizationId);

}
