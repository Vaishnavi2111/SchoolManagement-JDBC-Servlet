<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import = "java.util.List" %>
    <%@ page import="schoolapplication.entity.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Application</title>
</head>
<body>
	<h1>Student Details:-</h1>
	<table border = "1" cellpadding = "5">
		<thead>	
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Age</th>
				<th>Action</th>
			</tr>
		</thead>
		<tbody>
			<% 
				List<Student> list = (List<Student>)request.getAttribute("listofstudents");
				for (Student s : list) {
			%>
			<tr>
				<td><%= s.getId() %></td>
				<td><%= s.getName() %></td>
				<td><%= s.getAge() %></td>
				<td>
					<form action="edit.jsp" >
						<input type="submit" value="Edit">
					</form>
					<form action="delete.jsp">
						<input type="submit" value="Delete">
					</form>
				</td>
			</tr>
		</tbody>
		<% 
				}
		%>
	</table>
</body>
</html>