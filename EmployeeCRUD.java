import java.util.ArrayList;
import java.util.Scanner;
class Employee{
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

public class EmployeeCRUD {
    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
        public static void main(String[] args) {
        //MENU
        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Sort Employees");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> SearchEmployee();
                case 6 -> {sortEmployees();
                           viewEmployees();
                }
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

        /*add method */
        static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Employee e : employees) {
        if (e.id == id) {
        System.out.println("ID already exists!");
        return;
        }
      }
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        employees.add(new Employee(id, name, dept, salary));
        System.out.println("Employee added successfully!");
    }

        /*view method */
        static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (Employee e : employees) {
            System.out.println("ID: " + e.id +" | Name: " + e.name +" | Dept: " +
             e.department +" | Salary: " + e.salary);
        }
    }

        /*update method */
        static void updateEmployee() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Employee e : employees) {
            if (e.id == id) {
                System.out.print("Enter new Name: ");
                e.name = sc.nextLine();
                System.out.print("Enter new Department: ");
                e.department = sc.nextLine();
                System.out.print("Enter new Salary: ");
                e.salary = sc.nextDouble();
                sc.nextLine();
                System.out.println("Employee updated successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }

        /*delete method */
        static void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).id == id) {
                employees.remove(i);
                System.out.println("Employee deleted successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }

        /*sort method */
        static void sortEmployees() {
        for (int i = 0; i < employees.size() - 1; i++) {
            for (int j = 0; j < employees.size() - i - 1; j++) {
                if (employees.get(j).id > employees.get(j + 1).id) {
                    Employee temp = employees.get(j);
                    employees.set(j, employees.get(j + 1));
                    employees.set(j + 1, temp);
                }
            }
        }
    }

        /*search method*/
    static void SearchEmployee() {
        sortEmployees();
        if (employees.isEmpty()) {
        System.out.println("No employees to search.");
        return;
    }
        System.out.print("Enter ID to search: ");
        int target = sc.nextInt();
        int low = 0;
        int high = employees.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            Employee e = employees.get(mid);
            if (e.id == target) {
                System.out.println("\nEmployee Found:");
                System.out.println("ID: " + e.id +" | Name: " + e.name +" | Dept: " + 
                e.department +" | Salary: " + e.salary
                );
                return;
            }
            else if (target > e.id) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        System.out.println("Employee not found!");
    }
}
