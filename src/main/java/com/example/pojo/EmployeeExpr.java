package com.example.pojo;


import java.time.LocalDate;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeExpr {
    private Long id;
    private Long empId;
    private LocalDate begin;
    private LocalDate end;
    private String company;
    private String job;
}
