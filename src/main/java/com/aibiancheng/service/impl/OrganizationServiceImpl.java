package com.aibiancheng.service.impl;

import com.aibiancheng.entity.OrganizationEntity;
import com.aibiancheng.mapper.OrganizationMapper;
import com.aibiancheng.model.bo.organization.AddOrganizationBO;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.aibiancheng.utils.BaseAuthConstant.responseCode.SUCCESS_CODE;

/**
 * 描述:组织架构业务实现层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/6/20
 */
@Service("organizationService")
public class OrganizationServiceImpl implements OrganizationService {

    @Autowired
    private OrganizationMapper organizationMapper;

    @Override
    public RespJson addOrganization(AddOrganizationBO addOrganizationBO) {
        OrganizationEntity organizationEntity = new OrganizationEntity();
        organizationEntity.setOrgName(addOrganizationBO.getOrgName());
        organizationEntity.setOrgType(addOrganizationBO.getOrgType());
        organizationEntity.setOrgDesc(addOrganizationBO.getOrgDesc());
        organizationEntity.setOrgParentId(addOrganizationBO.getOrgParentId());
        organizationEntity.setPlatformId(addOrganizationBO.getPlatformId());
        organizationEntity.setOrgState((byte) 1); // 默认启用
        // TODO: 设置createUserId为当前登录用户ID
        organizationMapper.insertByEntity(organizationEntity);
        return new RespJson(SUCCESS_CODE, "新增组织成功");
    }
}
