package com.example.service;

import com.example.pojo.EmpJobData;

import java.util.List;
import java.util.Map;

public interface ReportService {


    EmpJobData getEmpJobData();

    List<Map<String, Long>> getEmpGenderData();
}
