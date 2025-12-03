package com.prerna.module;

import java.util.Comparator;

public class SortYear implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		return s1.getYear().compareTo(s2.getYear());
	}

}
