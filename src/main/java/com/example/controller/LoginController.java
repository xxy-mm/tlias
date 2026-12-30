package com.example.controller;


import com.example.pojo.Employee;
import com.example.pojo.LoginInfo;
import com.example.pojo.Result;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Result<LoginInfo> login(@RequestBody Employee employee) {
        LoginInfo loginInfo = employeeService.login(employee);
        if (loginInfo == null) {
            return Result.error("用户名或密码错误");
        }
        return Result.success(loginInfo);
    }
}