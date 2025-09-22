package com.jiujie.equip.controller.sys;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSort;
import com.jiujie.equip.controller.BaseController;
import com.jiujie.equip.service.sys.IRoleService;
import com.jiujie.equip.service.sys.IUserRoleService;
import com.jiujie.equip.service.sys.IUserService;
import com.jiujie.equip.util.PageCondition;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.sys.UserRoleVO;
import com.jiujie.equip.vo.sys.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 用户管理
 *
 * @author cjq
 * created on  2020/09/11
 */
@Controller
@RequestMapping("/sys/user")
@Tag(name = "用户相关")
@ApiSort(910)
@Slf4j
public class UserController extends BaseController {

    @Resource
    private IUserService userService;
    @Resource
    private IUserRoleService userRoleService;

    /**
     * 获取默认密码
     *
     * @return 响应结果
     */
    @RequestMapping(value = "/getDefaultPassword.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "科目列表和类别属性")
    @ApiOperationSupport(order = 1)
    public String getDefaultPassword() {

        return userService.getDefaultPassword();
    }
    @RequestMapping(value = "/checkLoggedIn.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "验证是否登录")
    @ApiOperationSupport(order = 2)
    public ResponseResult checkLoggedIn() {
        getCurrentUser();
        return new ResponseResult();
    }

    /**
     * 根据ID获取记录
     *
     * @return 响应结果
     */
    @RequestMapping(value = "/getUserInfo.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "获取当前用户")
    @ApiOperationSupport(order = 2)
    public ResponseResult getUserInfo() {
        return new ResponseResult(getCurrentUser());
    }

    @RequestMapping(method = RequestMethod.POST, value = "/getUserPage.json")
    @ResponseBody
    @Operation(summary = "用户分页列表")
    @ApiOperationSupport(order = 3)
    public PageCondition<UserVO, UserVO> getPage(@RequestBody PageCondition<UserVO, UserVO> page) {
        PageCondition<UserVO, UserVO> pageResult = userService.getPage(page);

        return pageResult;
    }

    @RequestMapping(value = "/getUserById.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "获取用户信息")
    @ApiOperationSupport(order = 4)
    public UserVO getUserById(String userId) {

        return userService.getUserInfoById(userId);
    }

    @RequestMapping(value = "/saveUser.json", method = RequestMethod.POST)
    @ResponseBody
    @Operation(summary = "保存用户")
    @ApiOperationSupport(order = 5)
    public ResponseResult saveUser(@RequestBody UserVO vo, HttpServletRequest request) {
        ResponseResult result = userService.save(vo, getCurrentUserId());
        return result;
    }

    @RequestMapping(value = "/findUserRoleListByUserId.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "用户角色列表")
    @ApiOperationSupport(order = 6)
    public List<UserRoleVO> findUserRoleListByUserId(String userId) {
        return userRoleService.findListByUserId(userId);
    }

    @PostMapping("/deleteUser.json")
    @ResponseBody
    @Operation(summary = "删除用户")
    @ApiOperationSupport(order = 7)
    public ResponseResult deleteUserById(String id) {
        return userService.deleteUserById(id, getCurrentUserId());
    }

    @GetMapping(value = "/resetPassword.json")
    @ResponseBody
    @Operation(summary = "重置密码")
    @ApiOperationSupport(order = 8)
    public ResponseResult resetPassword(String userId) {
        return userService.resetPassword(userId);
    }

    @RequestMapping(value = "/updatePassword.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "修改密码")
    @ApiOperationSupport(order = 9)
    public ResponseResult updatePassword(String oldPassword, String newPassword, String confirmNewPassword) {
        return userService.updatePassword(getCurrentUserId(), oldPassword, newPassword, confirmNewPassword);
    }

    @RequestMapping(value = "/updateDefaultPassword.json", method = RequestMethod.GET)
    @ResponseBody
    @Operation(summary = "修改密码", description = "不用旧密码校验")
    @ApiOperationSupport(order = 10)
    public ResponseResult updateDefaultPassword(String newPassword, String confirmNewPassword) {
        return userService.updateDefaultPassword(getCurrentUserId(), newPassword, confirmNewPassword);
    }
}
