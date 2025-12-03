<%@page import="com.prerna.servlet.StudentServ"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.prerna.module.Student, com.prerna.module.SortName"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Student Table</title>

<link rel="shortcut icon" href="sort.png" type="image/x-icon">
<link rel="stylesheet" href="style.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

</head>
<body>
	<div class="data">
		<table>
			<%
				String sort = request.getParameter("sort");
				String dir = request.getParameter("dir");
				if (sort == null)
					sort = "";
				if (dir == null)
					dir = "";
			%>
			<thead>
				<tr>
					<th><a href="Student">Student ID</a></th>
					<th>
						<div class="direct">
							<a href="Student?sort=name">Name</a>
							<a href="Student?sort=name&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
					<th>
						<div class="direct">
							<a href="Student?sort=dept">Department</a>
							<a href="Student?sort=dept&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
					<th>
						<div class="direct">
							<a href="Student?sort=year">Year</a>
							<a href="Student?sort=year&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
					<th>
						<div class="direct">
							<a href="Student?sort=gpa">GPA</a>
							<a href="Student?sort=gpa&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
					<th>
						<div class="direct">
							<a href="Student?sort=enroll_date">Enrollment Date</a> 
							<a href="Student?sort=enroll_date&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
					<th>
						<div class="direct">
							<a href="Student?sort=email">Email</a>
							<a href="Student?sort=email&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
					<th>
						<div class="direct">
							<a href="Student?sort=status">Status</a>
							<a href="Student?sort=status&dir=desc"><i class="fa-solid fa-arrow-down"></i></a>
						</div>
					</th>
				</tr>
			</thead>
			<tbody>
				<%
					List<Student> student = (List<Student>) request.getAttribute("students");
	
					for (Student s : student) {
				%>

				<tr>
					<td>STU-<% if (s.getId() >= 10) {%>0<%} else {%>00<%}%><%=s.getId()%></td>
					<td><%=s.getName()%></td>
					<td><%=s.getDepartment()%></td>
					<td><%=s.getYear()%></td>
					<td><%=s.getGpa()%></td>
					<td><%=s.getEnroll_date()%></td>
					<td><%=s.getEmail()%></td>
					<td><%=s.getStatus()%></td>
				</tr>

				<%
					}
				%>

			</tbody>
		</table>
	</div>

</body>
</html>
