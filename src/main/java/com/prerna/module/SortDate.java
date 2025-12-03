package com.prerna.module;

import java.util.Comparator;

public class SortDate implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {
		return s1.getEnroll_date().compareTo(s2.getEnroll_date());
	}

}
