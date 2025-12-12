package com.aibiancheng.service.impl;

import com.aibiancheng.entity.OrganizationUserEntity;
import com.aibiancheng.exception.CustomException;
import com.aibiancheng.mapper.OrganizationUserMapper;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.model.resp.RespJsonData;
import com.aibiancheng.service.OrganizationUserService;
import com.aibiancheng.utils.BaseAuthConstant;
import com.alibaba.fastjson.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 描述:组织用户关联服务实现层
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/7/23
 */
@Service("organizationUserService")
public class OrganizationUserServiceImpl implements OrganizationUserService {

    private static Logger logger = LoggerFactory.getLogger(OrganizationUserServiceImpl.class);

    @Autowired
    private OrganizationUserMapper organizationUserMapper;

    @Override
    public RespJson bindOrganizationUser(Long organizationId, Long userId) {
        try {
            logger.info("start bind organization user");
            logger.info("transfer parameters >> organizationId:{}, userId:{}", organizationId, userId);

            OrganizationUserEntity organizationUserEntity = new OrganizationUserEntity();
            organizationUserEntity.setOrgId(organizationId);
            organizationUserEntity.setUserId(userId);
            organizationUserMapper.insert(organizationUserEntity);

            logger.info("end bind organization user");
            return new RespJson(BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
        } catch (Exception e) {
            throw new CustomException(BaseAuthConstant.responseMessage.FAIL_MESSAGE);
        }
    }

    @Override
    public RespJson unbindOrganizationUser(Long organizationId, Long userId) {
        try {
            logger.info("start unbind organization user");
            logger.info("transfer parameters >> organizationId:{}, userId:{}", organizationId, userId);

            organizationUserMapper.deleteByOrganizationIdAndUserId(organizationId, userId);

            logger.info("end unbind organization user");
            return new RespJson(BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
        } catch (Exception e) {
            throw new CustomException(BaseAuthConstant.responseMessage.FAIL_MESSAGE);
        }
    }

    @Override
    public Long findOrganizationIdByUserId(Long userId) {
        try {
            logger.info("start find organization id by user id");
            logger.info("transfer parameters >> userId:{}", userId);

            Long organizationId = organizationUserMapper.findOrganizationIdByUserId(userId);

            logger.info("return parameter >> organizationId:{}", organizationId);
            logger.info("end find organization id by user id");
            return organizationId;
        } catch (Exception e) {
            throw new CustomException(BaseAuthConstant.responseMessage.FAIL_MESSAGE);
        }
    }

    @Override
    public RespJson findUserIdListByOrganizationId(Long organizationId) {
        try {
            logger.info("start find user id list by organization id");
            logger.info("transfer parameters >> organizationId:{}", organizationId);

            List<Long> userIdList = organizationUserMapper.findUserIdListByOrganizationId(organizationId);

            logger.info("return parameter >> userIdList:{}", JSON.toJSON(userIdList));
            logger.info("end find user id list by organization id");
            return new RespJsonData(userIdList, BaseAuthConstant.responseCode.SUCCESS_CODE, BaseAuthConstant.responseMessage.SUCCESS_MESSAGE);
        } catch (Exception e) {
            throw new CustomException(BaseAuthConstant.responseMessage.FAIL_MESSAGE);
        }
    }

}