<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Student Addition Form</title>
</head>
<body>
<h1>Issue </h1>
<form action="IssueServlet" method="post">
			<table style="with: 50%">
				<tr>
					<td>student id</td>
					<td><input type="text" name="s_id" /></td>
				</tr>
				<tr>
					<td>book_id</td>
					<td><input type="text" name="b_id" /></td>
				</tr>
				<tr>
					<td>Issue Date</td>
					<td><input type="text" name="issue_date" /></td>
				</tr>
					

			</table>
			<input type="submit" value="Submit" /></form>
</body>
</html>

