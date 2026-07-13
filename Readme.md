# Day1

Objective:
Creating Employee Service app that will add employee details and delete employee based on the Employee ID.

Tasks
* Created EmployeeServiceDTO with Employee details, which will be used in transfer data between the client and server(DB)
* Created Service Layer
  * Created EmployeeService Interface.
  * Implemented it in EmployeeServiceImp.
* Created Configuration class for bean declaration.
* Created main class for 
  * ApplicationContext Loading and instantiating bean, 
  * Instantiate the DTO using 'new' (Not via Spring context)
  * Testing the Service



# Day2

Objective:
Implement Dependency injection concept ( DI ) Using Constructor Injection - EmployeeServiceImpl is dependent on EmployeeRepository class

Tasks
* Created repository tier
  * Created repository Interface to transfer data from service layer to database
  * Implemented repository Interface
* Modified main class
* Modified Service as it is dependent on Repository ( Dependency Injection )


# Day3

Objective 1:
Implement Dependency injection concept ( DI ) Using Setter Injection - EmployeeServiceImpl is dependent on EmployeeRepository class

Tasks
* Modified the Spring configuration class based on Setter Injection.
* Modified EmployeeServiceImpl class based on Setter Injection.

Objective 2:
Implement Dependency Injection Using Annotations, Lambok, ComponentScan

Tasks
* Modified Spring Configuration file : added @ComponentScan(basePackages = "com.ankush") and removed all the bean declarations
* Modified EmployeeDTO : added lambok @Getter and @Setter annotations
* Modified Repository : added @Repository Stereotype annotation
* Modified Service : 
  * Commented the Constructor Injection and Setter Injection
  * Added @Service Stereotype annotation
  * Added @RequiredArgConstructor annotation from Lambok
  * Made Dependency class instance/object as final
    * We must keep the dependency object as final or else it will throw nullPointerException, final means java has to provide it value once and it will be the final value.
    * @RequiredArgConstructor annotation from Lambok creates dependent class constructor with the required Arguments of final type.
  