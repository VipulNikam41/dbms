import java.io.*;
import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom; 

public class Main 
{

	public static void main(String[] args) 
	{
		String username = "universitydb0041";
		String password = "123";
		String dbURL1 = "jdbc:postgresql://";
		String dbURL2 = "localhost:5432/university";

		String dbURL = dbURL1 + dbURL2;

		try (Connection connection = DriverManager.getConnection(dbURL, username, password)) 
		{
			System.out.println("Connected to PostgreSQL database!");
			GradeReport GR = new GradeReport(connection);

			connection.close();
		} 
		catch (SQLException e) 
		{
			System.out.println("sorry! Connection failed!");
			e.printStackTrace();
		} 
		catch (NumberFormatException e) 
		{
			e.printStackTrace();
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
}
