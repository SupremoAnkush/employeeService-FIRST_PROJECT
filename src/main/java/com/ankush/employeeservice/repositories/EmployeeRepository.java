package com.ankush.employeeservice.repositories;

import com.ankush.employeeservice.entity.EmployeeDTO;

public interface EmployeeRepository {
    String insert(EmployeeDTO employeeDTO);
    String delete(int id);


}
