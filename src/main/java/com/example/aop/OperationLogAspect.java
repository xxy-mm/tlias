package com.example.aop;


import com.example.mapper.OperationLogMapper;
import com.example.pojo.LogInfo;
import com.example.util.ThreadLocalUtil;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;

@Aspect
@Component
public class OperationLogAspect {

    @Autowired
    private OperationLogMapper operationLogMapper;

    @Around("pt()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {


        LogInfo logInfo = new LogInfo();
        LocalDateTime operateTime = LocalDateTime.now();
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            logInfo.setReturnValue(Objects.toString(result));
            return result;
        } catch (Exception e) {
            logInfo.setError(e.getLocalizedMessage());
            throw e;
        } finally {
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            Object[] methodParams = joinPoint.getArgs();
            Long costTime = System.currentTimeMillis() - start;
            logInfo.setClassName(className);
            logInfo.setMethodName(methodName);
            logInfo.setMethodParams(Arrays.toString(methodParams));
            logInfo.setCostTime(costTime);
            logInfo.setOperateEmpId(ThreadLocalUtil.get().getId());
            logInfo.setOperateTime(operateTime);
            logInfo.setOperateEmpName(ThreadLocalUtil.get().getName());
            operationLogMapper.insert(logInfo);
        }
    }

    @Pointcut("execution(* com.example.service.impl.*.update(..)) ||" +
            "execution(* com.example.service.impl.*.delete(..)) ||" +
            "execution(* com.example.service.impl.*.insert(..))")
    private void pt() {

    }
}
