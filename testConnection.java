import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class testConnection {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/EMPLOYEE_DB";
        String username="root";
        String password="password";
        try{
        Connection con= DriverManager.getConnection(url,username,password);
        System.out.println("Connection established");
        con.close();
        }catch (SQLException e){
            System.out.println("Connection failed: "+e.getMessage());
        }
        
        
    }
}