package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;

    /**
     * 登录查询
     */
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("登录信息：{}",emp);
        LoginInfo loginInfo = empService.log(emp);
        if(loginInfo != null){
            return Result.success(loginInfo);
        }
        return Result.error("登录失败，请检查你的密码或者账号");
    }
}
