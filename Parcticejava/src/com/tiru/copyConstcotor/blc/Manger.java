package com.tiru.copyConstcotor.blc;

public class Manger {
private int mangerid;
private String mangerName;

public Manger (Employee s)
{
	this.mangerid= s.getEmployeeid();
	this.mangerName=s.getEmpolyeeName();
}

@Override
public String toString() {
	return "Manger [mangerid=" + mangerid + ", mangerNmae=" + mangerName + "]";
}

}
