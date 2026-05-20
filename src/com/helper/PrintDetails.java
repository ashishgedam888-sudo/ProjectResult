package com.helper;

import com.entity.StudentData;
import com.studentDetails.StudentRepo;

public class PrintDetails {
	
	public void Studentdetails(StudentData d) {
		System.out.println("Student Id is : " + d.StudentId);
		System.out.println("Student Name is : " + d.StudentName);
		System.out.println("Student obtained in math : " + d.MathMarks);
		System.out.println("Student obtained in Science : " + d.ScienceMarks);
		System.out.println("Student obtained in History : " + d.HistoryMarks);
		System.out.println("Student obtained in Geography : " + d.GeographyMarks);
		System.out.println("Student Standard is : " + StudentData.Standard);
		System.out.println("====================================");
	}

}
