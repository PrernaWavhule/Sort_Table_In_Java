package com.prerna.module;

import java.util.Comparator;

public class SortDepartment implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		return s1.getDepartment().compareTo(s2.getDepartment());
	}

}
