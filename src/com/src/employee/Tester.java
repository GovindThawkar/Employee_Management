package com.src.employee;
import com.src.interfaces.Workable;
import com.src.interfaces.Reportable;
public class Tester extends Employee  implements Workable, Reportable {
    private String testingTool;
    private int experience;

    public Tester(int employeeId, String employeeName,
                  String email, int salary, String address,
                  String testingTool, int experience){
super(employeeId, employeeName, email, salary, address);
        this.testingTool = testingTool;
        this.experience = experience;
    }
    public void displayTesterDetails() {

        displayEmployeeDetails();

        System.out.println("Testing Tool: " + testingTool);
        System.out.println("Experience: " + experience + " years");
    }
    public void performWork(){
        System.out.println(testingTool);
    }
    public void generateReport(){
        System.out.println("Tester is generating a software testing report");
    }
    //Similar to Developer Class
}
