package com.aibiancheng.model.bo.organization;

/**
 * 描述:新增组织业务对象
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/7/24
 */
public class AddOrganizationBO {

    /** 组织名称 */
    private String orgName;

    /** 组织类别 */
    private String orgType;

    /** 组织描述 */
    private String orgDesc;

    /** 组织父id */
    private Long orgParentId;

    /** 平台id 绑定管理:平台下的组织*/
    private Long platformId;

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgType() {
        return orgType;
    }

    public void setOrgType(String orgType) {
        this.orgType = orgType;
    }

    public String getOrgDesc() {
        return orgDesc;
    }

    public void setOrgDesc(String orgDesc) {
        this.orgDesc = orgDesc;
    }

    public Long getOrgParentId() {
        return orgParentId;
    }

    public void setOrgParentId(Long orgParentId) {
        this.orgParentId = orgParentId;
    }

    public Long getPlatformId() {
        return platformId;
    }

    public void setPlatformId(Long platformId) {
        this.platformId = platformId;
    }
}
