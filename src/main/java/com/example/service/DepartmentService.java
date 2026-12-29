package com.example.service;

import com.example.pojo.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> findAll();

    void add(Department department);

    void update(Department department);

    void delete(Long departmentId);

    Department getById(Long departmentId);
}
