package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        System.out.println("1. Save Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Delete Employee");
        System.out.println("4. Get One Employee");
        System.out.println("5. Get All Employees");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter Employee Id: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Designation: ");
                String desig = sc.nextLine();

                if (service.saveEmployee(id, name, desig))
                    System.out.println("Employee saved successfully");
                else
                    System.out.println("Employee not saved");
                break;

            case 2:
                System.out.print("Enter Employee Id: ");
                id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter New Employee Name: ");
                name = sc.nextLine();
                System.out.print("Enter New Designation: ");
                desig = sc.nextLine();

                if (service.updateEmployee(id, name, desig))
                    System.out.println("Employee updated successfully");
                else
                    System.out.println("Employee not updated");
                break;

            case 3:
                System.out.print("Enter Employee Id to delete: ");
                id = sc.nextInt();

                if (service.deleteEmployee(id))
                    System.out.println("Employee deleted successfully");
                else
                    System.out.println("Employee not deleted");
                break;

            case 4:
                System.out.print("Enter Employee Id to fetch: ");
                id = sc.nextInt();

                Employee emp = service.getEmployee(id);
                if (emp != null) {
                    System.out.println("Employee Id: " + emp.getEmpId());
                    System.out.println("Employee Name: " + emp.getEmpName());
                    System.out.println("Designation: " + emp.getDesignation());
                } else {
                    System.out.println("Employee not found");
                }
                break;

            case 5:
                ArrayList<Employee> list = service.getAllEmployees();
                for (Employee e : list) {
                    System.out.println(e.getEmpId() + " " + e.getEmpName() + " " + e.getDesignation());
                }
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}