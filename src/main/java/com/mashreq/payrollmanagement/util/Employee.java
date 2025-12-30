package com.mashreq.payrollmanagement.util;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Employee {
    int id;
    String name;
    String department;
    long salary;
}
