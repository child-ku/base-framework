package com.aibiancheng.controller;

import com.aibiancheng.model.bo.user.AddUserBO;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.service.UserService;
import com.aibiancheng.service.OrganizationUserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

/**
 * 描述:用户控制器测试
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/7/23
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class UserControllerTest {

    @Autowired
    private UserService userService;

    @Autowired
    private OrganizationUserService organizationUserService;

    @Test
    public void testAddEmployee() {
        // 创建测试用户
        AddUserBO addUserBO = new AddUserBO();
        addUserBO.setUserName("test_employee");
        addUserBO.setNickName("测试员工");
        addUserBO.setUserPhone("13800138000");
        addUserBO.setUserEmail("test_employee@example.com");
        addUserBO.setUserState((byte) 1);
        addUserBO.setUserType((byte) 1);

        // 创建员工
        RespJson respJson = userService.addUser(addUserBO);
        assertEquals("success", respJson.getResponseCode());
        assertNotNull(respJson.getData());

        // 绑定到机构
        Long userId = (Long) respJson.getData();
        Long organizationId = 1L; // 假设机构ID为1
        respJson = organizationUserService.bindOrganizationUser(organizationId, userId);
        assertEquals("success", respJson.getResponseCode());

        // 查询员工所在机构
        Long orgId = organizationUserService.findOrganizationIdByUserId(userId);
        assertEquals(organizationId, orgId);

        // 解绑机构
        respJson = organizationUserService.unbindOrganizationUser(organizationId, userId);
        assertEquals("success", respJson.getResponseCode());

        // 删除员工
        respJson = userService.deleteUser(userId);
        assertEquals("success", respJson.getResponseCode());
    }

}