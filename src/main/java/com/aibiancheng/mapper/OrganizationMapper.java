package com.aibiancheng.mapper;

import com.aibiancheng.entity.OrganizationEntity;

/**
 * 描述:组织架构mapper
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
public interface OrganizationMapper {

    /**
     * 插入组织信息
     * @param organizationEntity
     * @return
     */
    int insertByEntity(OrganizationEntity organizationEntity);
}
