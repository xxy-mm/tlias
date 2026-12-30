package com.example.service;


import com.example.pojo.LogInfo;
import com.example.pojo.PageResult;

public interface LogService {

    PageResult<LogInfo> list(Integer page, Integer pageSize);
}
