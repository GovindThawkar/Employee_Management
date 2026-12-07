
package com.src.employee;

public class Employee {

    // Static variables

    private static String companyName = "Tech Solutions";
    private static int employeeCount = 0;


    // Instance variables

    private int employeeId;
    private String employeeName;
    private String email;
    private double salary;
    private String address;


    // Constructor

    public Employee(int employeeId, String employeeName,
                    String email, double salary, String address) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.salary = salary;
        this.address = address;

        employeeCount++;

        System.out.println("Employee constructor executed");
    }


    // Static methods

    public static String getCompanyName() {
        return companyName;
    }

    public static void setCompanyName(String companyName) {
        Employee.companyName = companyName;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }


    // Instance getter methods

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }

    public String getAddress() {
        return address;
    }


    // Instance method

    public void displayEmployeeDetails() {

        System.out.println("Company Name: " + companyName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Email: " + email);
        System.out.println("Salary: " + salary);
        System.out.println("Address: " + address);
    }
    //variables private , getter methods for each variable -> encapsulation
    // Why constructor -> to initialize an object
    // Why use "this" keyword ->assigning the received parameter value to the current -
    // object's variable //Industry perspective -----> //Emoployee is an entity/model class //PRivate fields protect object state //constructors initilaize objects //Getter expose required information //frameworks like Spring boot often use similar classes to represent database records
    // we will replace String Address with a seperate immutable Address Class
}
