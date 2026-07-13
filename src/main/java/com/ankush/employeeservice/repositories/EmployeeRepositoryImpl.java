package com.ankush.employeeservice.repositories;

import com.ankush.employeeservice.entity.EmployeeDTO;
import org.springframework.stereotype.Repository;


@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository{


    public String insert(EmployeeDTO employeeDTO){
        return employeeDTO.getEmpName()+ " Inserted";
    }

    public String delete(int id){
        return id + " deleted";
    }
}
