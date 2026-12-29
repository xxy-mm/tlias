package com.example.mapper;

import com.example.pojo.EmployeeExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmployeeExprMapper {

    int insertBatch(@Param("exprList") List<EmployeeExpr> exprList);

    int deleteByEmpIds(List<Long> employeeIds);

    List<EmployeeExpr> selectByEmpId(Long empId);
}
