
package com.src.employee;
import com.src.interfaces.Workable;
import com.src.interfaces.Reportable;
import com.src.interfaces.InterfaceA;
import com.src.interfaces.InterfaceB;
public class Manager extends Employee
        implements Workable, Reportable, InterfaceA, InterfaceB{

    private int teamSize;
    private String projectHandled;

    public Manager(int employeeId, String employeeName,
                   String email, int salary, String address,
                   int teamSize, String projectHandled) {

        super(employeeId, employeeName, email, salary, address);

        this.teamSize = teamSize;
        this.projectHandled = projectHandled;

//        System.out.println("Manager constructor executed");
    }

    public void displayManagerDetails() {

        displayEmployeeDetails();

        System.out.println("Team Size: " + teamSize);
        System.out.println("Project Handled: " + projectHandled);
    }
    public void showMessage() {

        InterfaceA.super.showMessage();

        InterfaceB.super.showMessage();
    }
    public void generateReport() {

        System.out.println(
                "Manager is generating a project progress report"
        );
    }
    public void performWork() {

        System.out.println(
                "Manager is managing the project and coordinating the team"
        );
    }
    //Similar to Tester Class
    //Developer object creation begins -> java starts executing Developer constructor.
    //super() executes -> Control goes to Employee constructor
    //Employee constructor executes -> Common employee variables are inherited
    //Contril returns to Developer-> programming language and experience are initialized
    //Developer constructor finishes -> The complete Developer object is initialized
}
