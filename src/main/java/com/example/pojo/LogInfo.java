package com.example.pojo;

import lombok.Data;

import java.time.LocalDateTime;

//operateEmpId number非必须操作人ID
//|- operateTime string非必须操作时间
//|- className string非必须类名
//|- methodName string非必须方法名
//|- methodParams string非必须方法请求参数
//|- returnValue string非必须返回值
//|- costTime number非必须执行耗时, 单位ms
//|- operateEmpName
@Data
public class LogInfo {
    private Long operateEmpId;
    private LocalDateTime operateTime;
    private String className;
    private String methodName;
    private String methodParams;
    private String returnValue;
    private Long costTime;
    private String operateEmpName;
    private String error;

}
