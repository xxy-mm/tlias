package com.example.service.impl;

import com.example.mapper.EmployeeExprMapper;
import com.example.mapper.EmployeeMapper;
import com.example.pojo.*;
import com.example.service.EmployeeService;
import com.example.util.JwtTokenUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private EmployeeExprMapper employeeExprMapper;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;


    @Override
    @Transactional
    public void deleteByIds(List<Long> employeeIds) {
        employeeMapper.deleteByIds(employeeIds);
        employeeExprMapper.deleteByEmpIds(employeeIds);
    }


    @Override
    public PageResult<Employee> findByPage(EmployeeQueryParam employeeQueryParam) {
        Page<Employee> p = PageHelper.startPage(employeeQueryParam.getPage(), employeeQueryParam.getPageSize()).doSelectPage(() -> employeeMapper.list(employeeQueryParam));
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    @Transactional
    public void add(Employee employee) {
        employee.setCreateTime(java.time.LocalDateTime.now());
        employee.setUpdateTime(java.time.LocalDateTime.now());
        employeeMapper.insert(employee);
        List<EmployeeExpr> exprList = employee.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            for (EmployeeExpr expr : exprList) {
                expr.setEmpId(employee.getId());
            }
            employeeExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public Employee getById(Long id) {
        Employee employee = employeeMapper.selectById(id);
        List<EmployeeExpr> exprList = employeeExprMapper.selectByEmpId(id);
        employee.setExprList(exprList);
        return employee;
    }

    @Override
    @Transactional
    public void update(Employee employee) {
        employeeMapper.update(employee);

        employeeExprMapper.deleteByEmpIds(List.of(employee.getId()));
        List<EmployeeExpr> exprList = employee.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            exprList.forEach(employeeExpr -> employeeExpr.setEmpId(employee.getId()));
            employeeExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public LoginInfo login(Employee employee) {
        Employee emp = employeeMapper.selectByUsername(employee.getUsername());
        if (emp == null || !Objects.equals(emp.getPassword(), employee.getPassword())) {
            return null;
        }
        LoginInfo loginInfo = new LoginInfo();
        loginInfo.setId(emp.getId());
        loginInfo.setUsername(emp.getUsername());
        loginInfo.setName(emp.getName());

        Map<String, Object> map = new HashMap<>();
        map.put("empId", emp.getId());
        map.put("username", emp.getUsername());
        map.put("name", emp.getName());

        loginInfo.setToken(jwtTokenUtil.generateToken(map));
        return loginInfo;
    }
}
