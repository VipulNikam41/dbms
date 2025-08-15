import java.io.*;
import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom; 

public class Student 
{	
	private boolean passed;
	
	public boolean isPassed() 
	{
		return passed;
	}
	
	private void setPassed(boolean passed) 
	{
		this.passed = passed;
	}
	
	public Student(Connection connection, String id, String grade, String course_id) 
	{	
		int num1 = 1;
		int num0 = 0;
		int num2 = 2;

		try 
		{
			String query2 = "Select COUNT(*) From takes WHERE id = ?";
			PreparedStatement checkingStudent = connection.prepareStatement(query2);
			checkingStudent.setString(num1, id);

			ResultSet countStudent = checkingStudent.executeQuery();
			countStudent.next();
			
			if(countStudent.getInt("count") != num0) 
			{
				String query3 = "UPDATE takes SET grade = ? Where id = ?";
				PreparedStatement updateGrade = connection.prepareStatement(query3);
				updateGrade.setString(num1, grade);
				updateGrade.setString(num2, id);
				updateGrade.executeUpdate();

				if (!grade.equals("F")) 
				{
					setPassed(true);

					String query4 = "Select credits From course Where course_id = ?";
					PreparedStatement getCredits = connection.prepareStatement(query4);
					getCredits.setString(1, course_id);
					ResultSet noOfCredits = getCredits.executeQuery();
					noOfCredits.next();

					String query5 = "SELECT tot_cred FROM student Where id = ?";
					PreparedStatement getTotalStudentCredits = connection.prepareStatement(query5);
					getTotalStudentCredits.setString(num1, id);
					ResultSet totalCreditsRow = getTotalStudentCredits.executeQuery();
					totalCreditsRow.next();

					int a = totalCreditsRow.getInt("tot_cred");
					int b = Integer.parseInt(noOfCredits.getString("credits"));

					int creditsToUpdate = a + b;

					String query6 = "UPDATE student SET tot_cred = ? Where id = ?";
					PreparedStatement updateTotalStudentCredits = connection.prepareStatement(query6);

					updateTotalStudentCredits.setInt(num1, creditsToUpdate);
					updateTotalStudentCredits.setString(num2, id);

					updateTotalStudentCredits.executeUpdate();
				}
			} 
			else 
			{
				System.out.println("Student doesn't exist with id : " + id);
			}
		} 
		catch (NumberFormatException | SQLException e) 
		{
			e.printStackTrace();
		}
		
	}
	
}
