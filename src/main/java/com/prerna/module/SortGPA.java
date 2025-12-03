package com.prerna.module;

import java.util.Comparator;

public class SortGPA implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		Float gpa1 = s1.getGpa();
		Float gpa2 = s2.getGpa();
		return gpa1.compareTo(gpa2);
	}

}
