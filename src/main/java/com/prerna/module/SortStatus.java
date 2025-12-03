package com.prerna.module;

import java.util.Comparator;

public class SortStatus implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		return s1.getStatus().compareTo(s2.getStatus());
	}

}
