package com.example.service;

import com.example.pojo.Employee;
import com.example.pojo.EmployeeQueryParam;
import com.example.pojo.LoginInfo;
import com.example.pojo.PageResult;

import java.util.List;

public interface EmployeeService {
    void deleteByIds(List<Long> employeeIds);

    PageResult<Employee> findByPage(EmployeeQueryParam employeeQueryParam);

    void add(Employee request);

    Employee getById(Long id);

    void update(Employee employee);

    LoginInfo login(Employee employee);
}
