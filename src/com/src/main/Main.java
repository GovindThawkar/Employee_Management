
package com.src.main;

import com.src.employee.Employee;
import com.src.employee.Developer;
import com.src.employee.Tester;
import com.src.employee.Manager;

import com.src.department.Department;

import com.src.project.Project;
import com.src.project.Task;

import com.src.interfaces.Workable;
import com.src.interfaces.Reportable;

import com.src.model.Address;


public class Main {

    public static void main(String[] args) {


        // 1. EMPLOYEE CREATION

        System.out.println("\n========== EMPLOYEE CREATION ==========");

        Employee e1 = new Employee(
                101, "Rahul", "rahul@gmail.com",
                45000, "Bengaluru"
        );

        Developer d1 = new Developer(
                102, "Rahul", "rahul@gmail.com",
                40000, "Pune", "Java", 1
        );

        Tester t1 = new Tester(
                103, "Priya", "priya@gmail.com",
                40000, "Pune", "Selenium", 1
        );

        Manager m1 = new Manager(
                104, "Amit", "amit@gmail.com",
                70000, "Mumbai", 8, "Banking Project"
        );



        // 2. DISPLAY EMPLOYEE DETAILS


        System.out.println("\n========== EMPLOYEE DETAILS ==========");

        e1.displayEmployeeDetails();

        System.out.println("======================================");

        d1.displayDeveloperDetails();

        System.out.println("======================================");

        t1.displayTesterDetails();

        System.out.println("======================================");

        m1.displayManagerDetails();



        // 3. DEPARTMENT MANAGEMENT


        System.out.println("\n========== DEPARTMENT MANAGEMENT ==========");

        Department development =
                new Department(1, "Development");

        Department testing =
                new Department(2, "Testing");

        Department management =
                new Department(3, "Management");


        // Add employees to departments

        development.addEmployee(d1);

        testing.addEmployee(t1);

        management.addEmployee(m1);


        // Display department details

        development.displayDepartmentDetails();

        testing.displayDepartmentDetails();

        management.displayDepartmentDetails();


        // Display employees

        development.displayEmployees();

        testing.displayEmployees();

        management.displayEmployees();


        // Search employee

        System.out.println("\n========== EMPLOYEE SEARCH ==========");

        Employee employeeResult = development.findEmployee(102);

        if (employeeResult != null) {

            System.out.println("Employee Found!");

            employeeResult.displayEmployeeDetails();

        } else {

            System.out.println("Employee Not Found!");
        }


        // =====================================
        // 4. PROJECT AND TASK MANAGEMENT
        // =====================================

        System.out.println("\n========== PROJECT MANAGEMENT ==========");
        Task task1 = new Task(
                201,
                "Login Page",
                "Develop login functionality",
                "PENDING"
        );

        Task task2 = new Task(
                202,
                "Fund Transfer",
                "Develop money transfer functionality",
                "IN_PROGRESS"
        );

        Task task3 = new Task(
                203,
                "Account Statement",
                "Generate account statements",
                "COMPLETED"
        );
        // Create projects

        Project p1 = new Project(
                501, "Banking Application",
                "Online banking software"
        );

        Project p2 = new Project(
                502, "Employee Portal",
                "Employee management software"
        );


        // Add tasks to projects

        p1.addTask(task1);

        p1.addTask(task2);

        p2.addTask(task3);


        // Display project details

        p1.displayProjectDetails();

        p2.displayProjectDetails();


        // Display tasks

        p1.displayAllTasks();

        p2.displayAllTasks();


        // Display total tasks

        System.out.println("\nTotal tasks in Banking Application: "
                + p1.getTotalTasks());

        System.out.println("Total tasks in Employee Portal: "
                + p2.getTotalTasks());


        // Search task

        System.out.println("\n========== TASK SEARCH ==========");

        Task taskResult = p1.findTask(202);

        if (taskResult != null) {

            System.out.println("Task Found!");

            taskResult.displayTaskDetails();

        } else {

            System.out.println("Task Not Found!");
        }


        // Update task status

        System.out.println("\n========== TASK STATUS UPDATE ==========");

        task1.setTaskStatus("COMPLETED");

        task1.displayTaskDetails();

        // =====================================
        // 5. WORKABLE INTERFACE
        // =====================================

        System.out.println("\n========== WORKABLE INTERFACE ==========");

        Workable developerWork = d1;

        Workable testerWork = t1;

        Workable managerWork = m1;

        developerWork.performWork();

        testerWork.performWork();

        managerWork.performWork();


        // =====================================
        // 6. REPORTABLE INTERFACE
        // =====================================

        System.out.println("\n========== REPORTABLE INTERFACE ==========");

        Reportable developerReport = d1;

        Reportable testerReport = t1;

        Reportable managerReport = m1;

        developerReport.generateReport();

        testerReport.generateReport();

        managerReport.generateReport();


        // =====================================
        // 7. DEFAULT METHOD CONFLICT
        // =====================================

        System.out.println("\n========== DEFAULT METHOD CONFLICT ==========");

        m1.showMessage();


        // =====================================
        // 8. IMMUTABLE ADDRESS
        // =====================================

        System.out.println("\n========== IMMUTABLE ADDRESS ==========");

        Address address = new Address(
                "12A", "MG Road",
                "Bengaluru", "Karnataka", "560001"
        );

        address.displayAddress();


        // =====================================
        // 9. STATIC MEMBERS
        // =====================================

        System.out.println("\n========== STATIC MEMBERS ==========");

        System.out.println("Company Name: "
                + Employee.getCompanyName());

        System.out.println("Total Employees Created: "
                + Employee.getEmployeeCount());


        // Change static company name

        Employee.setCompanyName("ABC Technologies");

        System.out.println("Updated Company Name: "
                + Employee.getCompanyName());


        // =====================================
        // 10. INSTANCE MEMBERS
        // =====================================

        System.out.println("\n========== INSTANCE MEMBERS ==========");

        d1.displayEmployeeDetails();

        t1.displayEmployeeDetails();

        m1.displayEmployeeDetails();


        System.out.println("\n========== APPLICATION COMPLETED ==========");

    }
}
