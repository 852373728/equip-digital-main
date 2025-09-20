package com.jiujie.equip.controller.sys;

import com.jiujie.equip.service.sys.impl.LoginUserService;
import com.jiujie.equip.util.ResponseResult;
import com.jiujie.equip.vo.RegistrationUser;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * @date 2024/5/22
 */
@RestController
public class LoginController {

    @Resource
    private LoginUserService loginUserService;



    @PostMapping("/registration")
    public ResponseResult registration(@RequestBody RegistrationUser registrationUser){

        loginUserService.registration(registrationUser);

        return new ResponseResult("注册成功");
    }


}
