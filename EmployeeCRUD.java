import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeCRUD {

    static Scanner sc = new Scanner(System.in);
    static EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> searchEmployee();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }


    static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee employee = new Employee(id, name, department, salary);

        if (dao.addEmployee(employee)) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Could not add employee (ID may already exist).");
        }
    }


    static void viewEmployees() {
        List<Employee> list = dao.viewEmployees();

        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (Employee e : list) {
            System.out.println("ID: " + e.id + " | Name: " + e.name +
                    " | Dept: " + e.department + " | Salary: " + e.salary);
        }
    }


    static void updateEmployee() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new Name: ");
        String name = sc.nextLine();

        System.out.print("Enter new Department: ");
        String department = sc.nextLine();

        System.out.print("Enter new Salary: ");
        double salary = sc.nextDouble();

        Employee employee = new Employee(id, name, department, salary);

        if (dao.updateEmployee(employee)) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }


    static void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }


    static void searchEmployee() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        Employee e = dao.searchEmployee(id);

        if (e != null) {
            System.out.println("\nEmployee Found:");
            System.out.println("ID: " + e.id + " | Name: " + e.name +
                    " | Dept: " + e.department + " | Salary: " + e.salary);
        } else {
            System.out.println("Employee not found!");
        }
    }
}