package com.tripati.blc;

public class Student {
	int studentId;
	String studentName;
	int studentMarks;
	char studentGrade;
	
	public void setStudentData(int id,String name,int marks) {
		studentId=id;
		studentName=name;
		studentMarks=marks;
	}
	public String displayDetails() {
		return "[name="+studentName+"id="+studentId+"marks="+studentMarks+"grade="+studentGrade+"]";
	}
	public void calculateGrade() {
		if(studentMarks > 90) {
			studentGrade ='A';
			
		}
		else if(studentMarks >= 81 && studentMarks<=90 ) {
			studentGrade = 'B';
			
		}
		else if(studentMarks >= 71 && studentMarks<=80) {
			studentGrade ='C';
			
		}
		else if(studentMarks >= 61 && studentMarks<=70) {
			studentGrade ='D';
			
		} else {
			studentGrade ='E';

		}
			



	}

}
