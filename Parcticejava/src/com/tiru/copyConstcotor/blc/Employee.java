package com.tiru.copyConstcotor.blc;

public class Employee {
 private int employeeid;
 private String empolyeeName;
 public Employee(int employeeid, String empolyeeName) 
 {
	
	this.employeeid = employeeid;
	this.empolyeeName = empolyeeName;
 }
 public int getEmployeeid() 
 {
	return employeeid;
 }
 public void setEmployeeid(int employeeid) 
 {
	this.employeeid = employeeid;
 }
 public String getEmpolyeeName() 
 {
	return empolyeeName;
 }
 public void setEmpolyeeName(String empolyeeName) 
 {
	this.empolyeeName = empolyeeName;
 }
 @Override
 public String toString() {
	return "Employee [employeeid=" + employeeid + ", empolyeeName=" + empolyeeName + "]";
 }
 
 
 
 
}
