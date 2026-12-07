package com.src.department;

import com.src.employee.Employee;


public class Department {
    private int departmentId;
    private String departmentName;
   private Employee[] employees;
   private int employeeCount;

    public Department(int departmentId,String departmentName){
        this.departmentId=departmentId;
        this.departmentName=departmentName;

        employees = new Employee[10];
        employeeCount=0;
    }
    public void addEmployee(Employee employee){
        if(employee==null){
            System.out.println("Invalid Employee");
            return;
        }
        if(employeeCount==employees.length){
            System.out.println("Employee already exist");
            return ;
        }
        if (findEmployee(employee.getEmployeeId()) != null) {
            System.out.println("Employee already exists");
            return;
        }
        employees[employeeCount] = employee;

        System.out.println(employee.getEmployeeName()+"added to "+ departmentName);
    }

    public void displayEmployees(){

        System.out.println(departmentName);

        for(int i = 0; i < employeeCount; i++){
            System.out.println(employees[i].getClass().getSimpleName());

            employees[i].displayEmployeeDetails();
        }

    }

    public Employee findEmployee(int employeeId){
        for(int i = 0; i < employeeCount; i++){
            if(employees[i].getEmployeeId()==employeeId){
                return employees[i];
            }
        }
        return null;
    }

    public void displayDepartmentDetails(){
        System.out.println(departmentId);
        System.out.println(departmentName);
        System.out.println(employeeCount);
    }
    //Why import Employee
    //Department class needs to work with Employee Objects but Employee belog to another package threfore we import it.
    //we didnt needed to import developer , tester and manager  because all three inherit Emploee
    //And department methods accept Employee refernces
    //Employee[] employees = Holds Object Refernces upto the size passed on execution
    //employeeCOunt tracks the current number of employees
    //private -> we dont want other classes directly modify the department information
    // we should not allow development.employeeCOunt = 100;
    //initialize the employee array here - > every new Department object will have its own storage
    //addEmployee(Employee employee)
    //this method accepts employee object as parameter and assigns it to department object
    //parameter type Employee -> polymorphism example -> development
    //addEmployee() method accepts employee object and asign it to the department
    //parameter type Employy because of polymorphism
    //development.addEmployee(d1);
    //development.addEmployee(t1);
    //development.addEmployee(m1); all these work // method accpets parent class refernce , so it can receive objects of all three child classes
    //suppose somebody writes development.addEmployee(null); without validation any operation related to it would cause a NullPointerException
    //we cheack if(findEmployee(employee.getEmployeeId())!= null)
    // we reuse our existing search method rather than writing the same searching logic again called code reusability
    //employees[i].getClass().getSimpleName()
    //this retrieves the actual runtime class name of the object like : d1 = developer, t1 = tester, m1 = manager
    //findEmployee() this method demonstrates returning objects from methods
    //public Employee findEmployee(int employeeId)
    //return type Employee because we want the actual employee object , not just a true/false result
    //Employee result = development.findEmployee(101); -> if the employee exists, the method returns that object , if doesnt return null
    //Question : can a methods can return an object -> yes, java methods can return objectsm provided the returned object is compatible with the declared return type.
    //displayDepartmentDetails() displayes department details
    //displayEmployee() displays employee information
    //getter methods -> int getDepartmentId(), getDepartmentName(), getEmployeeCount()
    //reason to use these methods -> other classes may need to retrieve department information
    //for example -> System.out.println(development.getDepartmentName());but they shouldnt directly access private instance variables










}
