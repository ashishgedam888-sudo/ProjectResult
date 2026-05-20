package com.studentDetails;
import com.entity.StudentData;

public class StudentRepo {
	
	public StudentData getS1Details() {
		StudentData d1 = new StudentData();
		d1.StudentId = 101;
		d1.StudentName ="rohan";
		d1.MathMarks = 40;
		d1.ScienceMarks = 60;
		d1.HistoryMarks = 80;
		d1.GeographyMarks =90;
		return d1;
	}
	public StudentData getS2Details() {
		StudentData d2 = new StudentData();
		d2.StudentId = 102;
		d2.StudentName ="ashish";
		d2.MathMarks = 43;
		d2.ScienceMarks = 63;
		d2.HistoryMarks = 83;
		d2.GeographyMarks = 93;	
		return d2;
	}
	public StudentData getS3Details() {
		StudentData d3 = new StudentData();
		d3.StudentId = 103;
		d3.StudentName ="vaibhav";
		d3.MathMarks = 80;
		d3.ScienceMarks = 81;
		d3.HistoryMarks = 82;
		d3.GeographyMarks = 83;
		return d3;
	}

}
