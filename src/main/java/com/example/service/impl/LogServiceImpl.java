package com.example.service.impl;

import com.example.mapper.OperationLogMapper;
import com.example.pojo.LogInfo;
import com.example.pojo.PageResult;
import com.example.service.LogService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    OperationLogMapper operationLogMapper;

    @Override
    public PageResult<LogInfo> list(Integer page, Integer pageSize) {
        Page<LogInfo> p = PageHelper.startPage(page, pageSize).doSelectPage(() ->
                operationLogMapper.list()
        );
        PageResult<LogInfo> pageResult = new PageResult<>(p.getTotal(), p.getResult());

        return pageResult;
    }
}
