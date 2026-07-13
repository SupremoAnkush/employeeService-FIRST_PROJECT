package com.ankush.employeeservice;

import com.ankush.employeeservice.entity.EmployeeDTO;
import com.ankush.employeeservice.services.EmployeeService;
import com.ankush.employeeservice.services.EmployeeServiceImpl;
import com.ankush.employeeservice.util.SpringConfiguration;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;


public class EmployeeServiceApplication {

    public static void main(String[] args) {

        EmployeeServiceImpl empService = null;
        // ApplicationContext Loading and instantiating bean
        AbstractApplicationContext context = new AnnotationConfigApplicationContext(SpringConfiguration.class);

        empService = (EmployeeServiceImpl) context.getBean("employeeServiceImpl");


///////////////////////////         DAY 1      ///////////////////////////
//        // Instantiate the DTO using 'new' (Not via Spring context)
//        EmployeeDTO newEmp1 = new EmployeeDTO(101, "Alice", "IT");
//        EmployeeDTO newEmp2 = new EmployeeDTO(102, "Bob", "Fin");
//
//        // Test Insert
//        System.out.println("--- Testing Insert ---");
//        empService.insert(newEmp1);
//        System.out.println(newEmp1.getEmpName()+ " Inserted");
//        empService.insert(newEmp2);
//        System.out.println(newEmp2.getEmpName()+ " Inserted");
//
//
//        // Test Delete
//        System.out.println("\n--- Testing Delete ---");
//        empService.delete(102);
//        System.out.println(newEmp2.getEmpName()+ " Deleted");

///////////////////////////        DAY 2        ////////////////////////////////////
        // Instantiate the DTO using 'new' (Not via Spring context)
        EmployeeDTO newEmp1 = new EmployeeDTO(101, "Alice", "IT");
        EmployeeDTO newEmp2 = new EmployeeDTO(102, "Bob", "Fin");

        // Test Insert
        System.out.println("--- Testing Insert ---");
        System.out.println(empService.insert(newEmp1));
        System.out.println(empService.insert(newEmp2));

        // Test Delete
        System.out.println("\n--- Testing Delete ---");
        System.out.println(empService.delete(102));


        context.close();
    }
}
