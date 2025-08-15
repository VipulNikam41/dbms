import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Advisor extends HttpServlet
{
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
		String go1 = "text/html;charset=UTF-8";
		response.setContentType(go1);
		String jdbc = null;
		
		String Advisor_id = request.getParameter("id");//getting student id as input from index.html page
		
		PrintWriter out = response.getWriter();
		
		Connection conn = null;
		Statement  stmt = null;
		
		String department_name = null;

		jdbc= "jdbc:postgresql://localhost:5432/university";
		String pass = "1234";
		String blanck = "";
		int num1 = 1, num0 =0;
		
		try 
		{
			out.println("<!DOCTYPE html>");//print in the form of HTML code
			out.println("<html>");

			out.println("<head>");
			out.println("<title>Query Servlet</title>");
			out.println("</head>");

			out.println("<body>");
			
			Class.forName("org.postgresql.Driver"); //loading postgres driver
						
			conn = DriverManager.getConnection(jdbc,pass,blanck);//postgres connection with username and password

			String q1 = " Select DISTINCT dept_name, ID From advisor,instructor ";
			String q2 = "Where instructor.ID = advisor.i_id AND ID=? ";
			String query = q1 + q2;

			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(num1, Advisor_id);
			
			ResultSet rset = ps.executeQuery();
			
			int count=num0;

			while(rset.next()) 
			{
				department_name=rset.getString("dept_name");//getting student name and storing in a variable
				++count;
			}
			String g1 = "Advisor id is " +Advisor_id;
			String g2 = " Department is "+ department_name;
			String go2 = g1 +g2;

			out.println(go2);

			out.println("<p>==== " + count + " row/s found ====</p>");

			out.println("</body>");
			out.println("</html>");
		} 
		catch (SQLException ex) 
		{
			ex.printStackTrace();
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
		finally 
		{
			out.close();
			try 
			{
				if(stmt != null) 
				{
					stmt.close();
				}
				if (conn != null) 
				{
					conn.close();  // closing connection and statement variables
				}
			} 
			catch (SQLException ex) 
			{
				ex.printStackTrace();
			}
		}
	}
}