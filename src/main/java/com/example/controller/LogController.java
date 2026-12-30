package com.example.controller;

import com.example.pojo.LogInfo;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping("/page")
    public Result<PageResult<LogInfo>> list(Integer page, Integer pageSize) {

        return Result.success(logService.list(page, pageSize));
    }
}
