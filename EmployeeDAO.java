import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/EMPLOYEE_DB";

    private static final String USER = "root";

    private static final String PASSWORD = "YOUR_SQL_PASSWORD";


    // CREATE
    public boolean addEmployee(Employee employee) {

        String sql =
                "INSERT INTO employees(id, name, department, salary) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setInt(1, employee.id);
            pst.setString(2, employee.name);
            pst.setString(3, employee.department);
            pst.setDouble(4, employee.salary);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }


    // READ (all)
    public List<Employee> viewEmployees() {

        List<Employee> list = new ArrayList<>();

        String sql =
                "SELECT * FROM employees ORDER BY id";

        try (Connection con =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst =
                     con.prepareStatement(sql);
             ResultSet rs =
                     pst.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return list;
    }


    // UPDATE
    public boolean updateEmployee(Employee employee) {

        String sql =
                "UPDATE employees " +
                "SET name = ?, department = ?, salary = ? " +
                "WHERE id = ?";

        try (Connection con =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setString(1, employee.name);
            pst.setString(2, employee.department);
            pst.setDouble(3, employee.salary);
            pst.setInt(4, employee.id);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }


    // DELETE
    public boolean deleteEmployee(int id) {

        String sql =
                "DELETE FROM employees WHERE id = ?";

        try (Connection con =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }


    // SEARCH (single)
    public Employee searchEmployee(int id) {

        String sql =
                "SELECT * FROM employees WHERE id = ?";

        try (Connection con =
                     DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setInt(1, id);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("department"),
                            rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }
}