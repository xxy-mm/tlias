package com.example.service.impl;

import com.example.mapper.DepartmentMapper;
import com.example.pojo.Department;
import com.example.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> findAll() {
        return departmentMapper.listAll();
    }

    @Override
    public void add(Department department) {
        department.setCreateTime(LocalDateTime.now());
        department.setUpdateTime(LocalDateTime.now());
        this.departmentMapper.insert(department);
    }

    @Override
    public void update(Department department) {
        department.setUpdateTime(LocalDateTime.now());
        this.departmentMapper.update(department);
    }

    @Override
    public void delete(Long departmentId) {
        this.departmentMapper.deleteById(departmentId);
    }

    @Override
    public Department getById(Long departmentId) {
        return this.departmentMapper.getById(departmentId);
    }
}
