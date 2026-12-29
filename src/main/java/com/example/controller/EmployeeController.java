package com.example.controller;

import com.example.pojo.Employee;
import com.example.pojo.EmployeeQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emps")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public Result<PageResult<Employee>> findByPage(EmployeeQueryParam employeeQueryParam) {
        PageResult<Employee> pageResult = employeeService.findByPage(employeeQueryParam);
        return Result.success(pageResult);
    }

    @DeleteMapping
    public Result<Void> deleteByIds(@RequestParam List<Long> ids) {
        employeeService.deleteByIds(ids);
        return Result.success();
    }

    @PostMapping
    public Result<Void> add(@RequestBody Employee employee) {
        employeeService.add(employee);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Employee> getById(@PathVariable Long id) {
        Employee employee = employeeService.getById(id);
        return Result.success(employee);
    }

    @PutMapping
    public Result<Employee> update(@RequestBody Employee employee) {
        employeeService.update(employee);
        return Result.success();
    }


}
