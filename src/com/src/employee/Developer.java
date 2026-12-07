package com.src.employee;
import com.src.interfaces.Workable;
import com.src.interfaces.Reportable;
public class Developer extends Employee implements Workable, Reportable{
    private String programmingLanguage;
    private int experience;

    public Developer(int employeeId,String employeeName,String email,int salary,String address,String programmingLanguage,int experience){
        super(employeeId,employeeName,email,salary,address);
        this.programmingLanguage = programmingLanguage;
        this.experience=experience;
    }
    public void displayDeveloperDetails(){
        displayEmployeeDetails();

        System.out.println("Programming Language: "+programmingLanguage);
        System.out.println("Experience: "+experience+"years");
    }
    public void performWork(){
        System.out.println(programmingLanguage);
    }
    public void generateReport(){
        System.out.println("Developer is generating a technical developemtn report");
    }


    //extends means Developer inherits accessible members and behaviors from Employee
    //so it can use getEmployeeId, ..Name,salary,displayEmployeeDetails()
    //super(employeeId, employeeName, email, salary, address);
    //it calls the parent class constructor




}
