package com.example.mapper;

import com.example.pojo.Employee;
import com.example.pojo.EmployeeQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmployeeMapper {


    List<Employee> list(EmployeeQueryParam employeeQueryParam);


    Employee selectById(@Param("id") Long employeeId);

    int insert(Employee employee);


    int deleteByIds(@Param("ids") List<Long> employeeId);


    int update(Employee employee);
}
