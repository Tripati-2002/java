package com.synirioBased.blc;

public class Manager {
	private int managerId;
	private String managerName ;
	private double basicSalary;
	private double hraper;
	private double daper;
	private double projectAllowance;
	public Manager(int managerId, String managerName, double basicSalary, double hraper, double daper,
			double projectAllowance) {
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		this.hraper = hraper;
		this.daper = daper;
		this.projectAllowance = projectAllowance;
	}
	
	public double calculateGrossSalary()
	{
		return basicSalary+hraper+daper+projectAllowance;
	}

	@Override
	public String toString() {
		return "Manager [managerId=" + managerId + ", managerName=" + managerName + ", basicSalary=" + basicSalary
				+ ", hraper=" + hraper + ", daper=" + daper + ", projectAllowance=" + projectAllowance + "]";
	}
	
}
