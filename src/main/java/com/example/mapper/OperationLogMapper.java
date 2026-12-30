package com.example.mapper;

import com.example.pojo.LogInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OperationLogMapper {


    int insert(LogInfo logInfo);

    @Select("SELECT * FROM operation_log ORDER BY operate_time DESC")
    List<LogInfo> list();
}
