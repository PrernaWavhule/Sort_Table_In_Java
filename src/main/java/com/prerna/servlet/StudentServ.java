package com.prerna.servlet;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.prerna.dao.StudentDAOImpl;
import com.prerna.module.SortDate;
import com.prerna.module.SortDepartment;
import com.prerna.module.SortEmail;
import com.prerna.module.SortGPA;
import com.prerna.module.SortName;
import com.prerna.module.SortStatus;
import com.prerna.module.SortYear;
import com.prerna.module.Student;


@WebServlet("/Student")
public class StudentServ extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		StudentDAOImpl std = new StudentDAOImpl();
		List<Student> students =  std.getAllStudents();
		
		request.setAttribute("students", students);
		
		String sort = request.getParameter("sort");
		String dir = request.getParameter("dir");
		
		if("name".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortName());
		} else if("dept".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortDepartment());
		} else if("year".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortYear());
		} else if("gpa".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortGPA());
		}else if("enroll_date".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortDate());
		}else if("email".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortEmail());
		}else if("status".equalsIgnoreCase(sort)) {
			Collections.sort(students, new SortStatus());
		}
		
		if("desc".equalsIgnoreCase(dir)) {
			Collections.reverse(students);
		}
		
		request.getRequestDispatcher("student.jsp").forward(request, response);
	}

}
