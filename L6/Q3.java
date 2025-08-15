import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Lab_6_Q3 
{
    public static void main(String[] args) 
    {
        String dbURL = "jdbc:postgresql://localhost:5432/university";
		String user = "postgres";
        String pass = "#########";
        
        String fail = "sorry! Connection failure occurred.";
		String Successful = "process successful";
		
		try(Connection connection = DriverManager.getConnection(dbURL, user,pass)) 
        {
			System.out.println("Java JDBC PostgreSQL Example");
			System.out.println("Connected to PostgreSQL database!");
            Statement statement = connection.createStatement();
            
            PreparedStatement smt = connection.prepareStatement("UPDATE instructor SET dept_name = ? WHERE name = ?");

            String sub = "Math";
            String teach = "Levine";

			smt.setString(1, sub);
			smt.setString(2, teach);
			
            int count = smt.executeUpdate();
            String f1 = " record updated";
            System.out.println(count + f1);
            System.out.println(Successful);
			
        } 
        catch(SQLException e) 
        {
			System.out.println(fail);
			e.printStackTrace();
		}
	}
}