package com.ankush.employeeservice.util;

import com.ankush.employeeservice.repositories.EmployeeRepositoryImpl;
import com.ankush.employeeservice.services.EmployeeService;
import com.ankush.employeeservice.services.EmployeeServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.ankush")
public class SpringConfiguration {
//
//    @Bean
//    EmployeeRepositoryImpl employeeRepository() {
//        return new EmployeeRepositoryImpl();
//    }
//
//
////  BEAN USED FOR CONSTRUCTOR INJECTION
////    @Bean
////    EmployeeServiceImpl employeeServiceImpl() {
////        return new EmployeeServiceImpl(employeeRepository());
////    }
//
////  BEAN USED FOR SETTER INJECTION
//    @Bean
//    EmployeeServiceImpl employeeServiceImpl(){
////        EmployeeServiceImpl employee = new EmployeeServiceImpl();
////        employee.setEmployeeRepositoryImpl(employeeRepository());
////        return employee;
//        return new EmployeeServiceImpl().setEmployeeRepositoryImpl(employeeRepository());
//    }

}
