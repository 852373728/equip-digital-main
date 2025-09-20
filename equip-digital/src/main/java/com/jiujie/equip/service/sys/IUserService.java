package com.jiujie.equip.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.jiujie.equip.exception.MyBusinessException;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.UserVO;

import java.util.List;

/**
 * Created by zhengzheng on 2021/1/25.
 */
public interface IUserService extends IService<UserVO> {

    String getDefaultPassword();

    /**
     * 获取登录用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    UserVO getLoginUser(String username);

    /**
     * 获取用户信息
     *
     * @param id 用户ID
     * @return 实体
     */
    UserVO getUserInfoById(String id);

    /**
     * 用户页面
     *
     * @param page 页面对象
     * @return 页面对象
     */
    PageCondition<UserVO, UserVO> getPage(PageCondition<UserVO, UserVO> page);

    PageCondition<UserVO, UserVO> getProductionUserPage(PageCondition<UserVO, UserVO> page);

    /**
     * 用户保存
     *
     * @param userVO 用户对象
     * @param userId 当前用户ID
     * @return 响应结果
     */
    ResponseResult save(UserVO userVO, String userId) throws MyBusinessException;

    /**
     * 用户保存
     *
     * @param userList 用户对象列表
     * @param userId 当前用户ID
     * @return 响应结果
     */
    ResponseResult save(List<UserVO> userList, String userId);

    /**
     * 校验
     *
     * @param userVO 用户对象
     * @throws MyBusinessException 业务异常
     */
    void validate(UserVO userVO) throws MyBusinessException;

    /**
     * 重置密码
     *
     * @param userId 用户ID
     * @return 响应结果
     */
    ResponseResult resetPassword(String userId);

    /**
     * 根据id删除用户
     *
     * @param userId
     * @return
     */
    ResponseResult deleteUserById(String userId, String currentUserId) throws MyBusinessException;

    List<UserVO> getUserByRoleLevelAndRole(String roleLevel, String role) throws MyBusinessException;

    /**
     * 获取用户信息
     *
     * @param id 用户ID
     * @return 实体
     */
    UserVO getUserById(String id) throws MyBusinessException;


    /**
     * 修改密码
     *
     * @param userId             用户ID
     * @param oldPassword        旧密码
     * @param newPassword        新密码
     * @param confirmNewPassword 确认新密码
     * @return 响应结果
     */
    ResponseResult updatePassword(String userId, String oldPassword, String newPassword, String confirmNewPassword) throws MyBusinessException;

    /**
     * 修改默认密码
     *
     * @param userId
     * @param newPassword
     * @param confirmNewPassword
     * @return
     */
    ResponseResult updateDefaultPassword(String userId, String newPassword, String confirmNewPassword);

    /**
     * 获取用户信息
     *
     * @param realName 用户名称
     * @param corpId 企业id
     * @return 实体
     */
    List<UserVO> getUserByRealName(String realName, String corpId) throws MyBusinessException;

    /**
     * 获取用户列表
     * @param corpId 企业id
     * @return 实体
     */
    List<UserVO> getListByCorpId(String corpId) throws MyBusinessException;

    void updateLoginData(String id, String ipAddress);

    UserVO loginCheck(String phone, String password, String deviceuuid) throws MyBusinessException;

    ResponseResult changeFactory(String newFactoryId, String userId) throws MyBusinessException;

    /**
     * 获取用户信息
     *
     * @param userIds
     * @return 实体
     */
    List<UserVO> getUserByIds(List<String> userIds) throws MyBusinessException;

    ResponseResult changeActive(String id, String active, String userId);

    long checkPhone(String id, String phone);

    ResponseResult importSave(List<UserVO> insertList, List<UserVO> updateList, String userId) throws MyBusinessException;
}
