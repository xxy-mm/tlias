package com.example.service.impl;

import com.example.mapper.EmployeeMapper;
import com.example.pojo.EmpJobData;
import com.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    EmployeeMapper employeeMapper;

    @Override
    public EmpJobData getEmpJobData() {
        List<Map<String, Object>> empJobData = employeeMapper.getEmpJobData();
        List<String> jobList = empJobData.stream().map(row -> String.valueOf(row.get("pos"))).toList();
        List<Long> dataList = empJobData.stream().map(row -> ((Number) row.get("num")).longValue()).toList();

        return new EmpJobData(jobList, dataList);
    }

    @Override
    public List<Map<String, Long>> getEmpGenderData() {
        return employeeMapper.getEmpGenderData();

    }
}
