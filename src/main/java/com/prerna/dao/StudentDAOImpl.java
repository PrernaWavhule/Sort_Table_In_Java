package com.prerna.dao;

import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.prerna.db.DBConnection;
import com.prerna.module.Status;
import com.prerna.module.Student;

public class StudentDAOImpl implements StudentDAO{
	
	Connection con = DBConnection.getConnection();
	
	String GET_ALL = "select * from stud";

	@Override
	public List<Student> getAllStudents() {
		List<Student> studList = new ArrayList<Student>();
		try(PreparedStatement pstmt = con.prepareStatement(GET_ALL); ResultSet res = pstmt.executeQuery()){
			while(res.next()) {
				Student s = new Student(res.getInt("stud_id"), res.getString("name"), res.getString("dept"),
										res.getString("year"),res.getFloat("gpa"), res.getDate("enrollment_date"), 
										res.getString("email"),Status.valueOf(res.getString("status"))
										);
				studList.add(s);
			}
		} catch (Exception e) {
			e.printStackTrace();;
		}
		return studList;
	}

}
