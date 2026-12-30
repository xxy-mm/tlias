package com.example.controller;

import com.example.pojo.EmpJobData;
import com.example.pojo.Result;
import com.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result<EmpJobData> getEmpJobData() {
        EmpJobData data = reportService.getEmpJobData();
        return Result.success(data);
    }

    @GetMapping("/empGenderData")
    public Result<List<Map<String, Long>>> getEmpGenderData() {
        List<Map<String, Long>> data = reportService.getEmpGenderData();
        return Result.success(data);
    }
}
