import java.io.*;
import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom; 

public class GradeReport 
{

	public GradeReport(Connection connection) throws NumberFormatException, IOException, SQLException 
	{
		String line1 = "/home/Vipul/Sem 5/DBMS/Lab/";
		String line2 = "Home Assignment/grdreport.csv";

		String csvFile = line1 + line2;

		BufferedReader csvLine = new BufferedReader(new FileReader(csvFile));

		String csv_row = null;
		int student_add = 0, student_pass = 0;

		while ((csv_row = csvLine.readLine()) != null) 
		{
			String info[] = csv_row.split(",");
			String query1 = "Select COUNT(*) From course Where course_id = ?";

			String id = info[0];
			String course_id = info[1];
			String grade = info[5];

			int num = 1;
			int num0 = 0;

			student_add = student_add + num;

			PreparedStatement checkingCourse = connection.prepareStatement(query1);
			checkingCourse.setString(num, course_id);

			ResultSet countCourse = checkingCourse.executeQuery();
			countCourse.next();

			if (countCourse.getInt("count") != num0) 
			{

				Student stud = new Student(connection, id, grade, course_id);

				if (stud.isPassed()) 
				{
					student_pass = student_pass + num;
				}
			} 
			else 
			{
				System.out.println("The course " + course_id + " does not exists");
			}
		}


		System.out.println("No. of students in the grade report : " + student_add);
		System.out.println("No. of students that have passed : " + student_pass);
		String fin = student_add - student_pass;
		System.out.println("No. of students with FF grade : " + fin);

		csvLine.close();

		connection.close();
	}
}
