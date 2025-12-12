package com.aibiancheng.service;

import com.aibiancheng.model.bo.user.AddUserBO;
import com.aibiancheng.model.bo.user.EditUserBO;
import com.aibiancheng.model.resp.RespJson;
import com.aibiancheng.page.PagingBean;
import com.aibiancheng.page.UserListQueryBO;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * 描述:用户服务测试
 * 作者:LevelCoder
 * 邮箱:LevelCoder@126.com
 * 版本:V1.0.0
 * 时间:2018/7/23
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    public void testAddUser() {
        AddUserBO addUserBO = new AddUserBO();
        addUserBO.setUserName("test_user");
        addUserBO.setNickName("测试用户");
        addUserBO.setUserPhone("13800138001");
        addUserBO.setUserEmail("test_user@example.com");
        addUserBO.setUserState((byte) 1);
        addUserBO.setUserType((byte) 1);

        RespJson respJson = userService.addUser(addUserBO);
        assertEquals("success", respJson.getResponseCode());
        assertNotNull(respJson.getData());
    }

    @Test
    public void testEditUser() {
        // 先创建一个用户
        AddUserBO addUserBO = new AddUserBO();
        addUserBO.setUserName("test_edit_user");
        addUserBO.setNickName("测试编辑用户");
        addUserBO.setUserPhone("13800138002");
        addUserBO.setUserEmail("test_edit_user@example.com");
        addUserBO.setUserState((byte) 1);
        addUserBO.setUserType((byte) 1);

        RespJson respJson = userService.addUser(addUserBO);
        Long userId = (Long) respJson.getData();

        // 编辑用户
        EditUserBO editUserBO = new EditUserBO();
        editUserBO.setId(userId);
        editUserBO.setNickName("编辑后的测试用户");
        editUserBO.setUserPhone("13800138003");
        editUserBO.setUserEmail("test_edit_user_updated@example.com");
        editUserBO.setUserState((byte) 2);
        editUserBO.setUserType((byte) 2);

        respJson = userService.editUser(editUserBO);
        assertEquals("success", respJson.getResponseCode());

        // 删除用户
        userService.deleteUser(userId);
    }

    @Test
    public void testViewUserList() {
        UserListQueryBO userListQueryBO = new UserListQueryBO();
        userListQueryBO.setPageSize(10);
        userListQueryBO.setCurrentPage(1);

        PagingBean pagingBean = userService.viewUserList(userListQueryBO);
        assertNotNull(pagingBean);
        assertTrue(pagingBean.getTotalCount() >= 0);
    }

    @Test
    public void testDeleteUser() {
        // 先创建一个用户
        AddUserBO addUserBO = new AddUserBO();
        addUserBO.setUserName("test_delete_user");
        addUserBO.setNickName("测试删除用户");
        addUserBO.setUserPhone("13800138004");
        addUserBO.setUserEmail("test_delete_user@example.com");
        addUserBO.setUserState((byte) 1);
        addUserBO.setUserType((byte) 1);

        RespJson respJson = userService.addUser(addUserBO);
        Long userId = (Long) respJson.getData();

        // 删除用户
        respJson = userService.deleteUser(userId);
        assertEquals("success", respJson.getResponseCode());
    }
}