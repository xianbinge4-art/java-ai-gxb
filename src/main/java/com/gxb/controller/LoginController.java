package com.gxb.controller;

import com.gxb.pojo.Emp;
import com.gxb.pojo.LoginInfo;
import com.gxb.pojo.Result;
import com.gxb.service.impl.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class LoginController {
    @Autowired
    private EmpService empService;
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("登录:{}",emp);
       LoginInfo info= empService.login(emp);
       if(info!=null){
           return Result.success(info);
       }
       return Result.error("用户名或者密码不对");
    }
}
