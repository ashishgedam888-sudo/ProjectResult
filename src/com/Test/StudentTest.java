package com.Test;

import java.util.Scanner;

import com.entity.StudentData;
import com.helper.PrintDetails;
import com.studentDetails.StudentRepo;

public class StudentTest {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Id : ");
		int id = sc.nextInt();

		StudentRepo repo = new StudentRepo();
		PrintDetails details = new PrintDetails();
		
		switch (id) {
		case 101: {
			StudentData d1 = repo.getS1Details();
			details.Studentdetails(d1);
			break;
		}
		case 102: {
			StudentData d2 = repo.getS2Details();
			details.Studentdetails(d2);
			break;
		}
		case 103: {
			StudentData d3 = repo.getS3Details();
			details.Studentdetails(d3);
			break;
		}
		default:
			System.out.println("Unexpected value: " + id);
		}
	}

}
