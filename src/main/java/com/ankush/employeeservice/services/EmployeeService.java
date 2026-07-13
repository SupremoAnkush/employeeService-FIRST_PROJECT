package com.ankush.employeeservice.services;

import com.ankush.employeeservice.entity.EmployeeDTO;

public interface EmployeeService {
    String insert(EmployeeDTO emp);

    String delete(int id);
}
