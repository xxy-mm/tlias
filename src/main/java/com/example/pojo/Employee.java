package com.example.pojo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class Employee {
    private Long id;
    private String username;
    private String password;
    private String name;
    private Integer gender;
    private String phone;
    private Integer job;
    private Long salary;
    private String image;
    private LocalDate entryDate;
    private Long deptId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // additional fields
    private String deptName;
    private List<EmployeeExpr> exprList;
}
