package com.ankush.employeeservice.services;

import com.ankush.employeeservice.entity.EmployeeDTO;
import com.ankush.employeeservice.repositories.EmployeeRepositoryImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{
//  Example of Dependency Injection ( DI ) - EmployeeServiceImpl is dependent on EmployeeRepositoryImpl class
    private final EmployeeRepositoryImpl employeeRepositoryImpl;

/////////////////////   CONSTRUCTOR INJECTION   ///////////////////////////
//    public EmployeeServiceImpl(EmployeeRepositoryImpl employeeRepositoryImpl) {
//        this.employeeRepositoryImpl = employeeRepositoryImpl;
//    }

/////////////////////    SETTER INJECTION   ///////////////////////////
//    public EmployeeServiceImpl setEmployeeRepositoryImpl(EmployeeRepositoryImpl employeeRepositoryImpl) {
//        this.employeeRepositoryImpl = employeeRepositoryImpl;
//        return this;
//    }

    @Override
    public String insert(EmployeeDTO emp) {
        System.out.println("Service: Processing insert request...");
        return employeeRepositoryImpl.insert(emp);
    }

    @Override
    public String delete(int id) {
        System.out.println("Service: Processing delete request...");
        return employeeRepositoryImpl.delete(id);
    }

}
