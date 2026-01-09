package com.synirioBased.blc;

public class Sourcing {
	private int sourceId;
	private String sourcaName   ;
	private double basicSalary;
	private double hraper;
	private double daper;
	private int enrollmentTarget;
	private int enrollmentReached;
	private double perkPerEnrollment;
	public Sourcing(int sourceId, String sourcaName, double basicSalary, double hraper, double daper,
			int enrollmentTarget, int enrollmentReached, double perkPerEnrollment) {
		super();
		this.sourceId = sourceId;
		this.sourcaName = sourcaName;
		this.basicSalary = basicSalary;
		this.hraper = hraper;
		this.daper = daper;
		this.enrollmentTarget = enrollmentTarget;
		this.enrollmentReached = enrollmentReached;
		this.perkPerEnrollment = perkPerEnrollment;
	}
	
	public double calculateGrossSalary()
	{
		return basicSalary+hraper+daper+(((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment);
	}

	@Override
	public String toString() {
		return "Sourcing [sourceId=" + sourceId + ", sourcaName=" + sourcaName + ", basicSalary=" + basicSalary
				+ ", hraper=" + hraper + ", daper=" + daper + ", enrollmentTarget=" + enrollmentTarget
				+ ", enrollmentReached=" + enrollmentReached + ", perkPerEnrollment=" + perkPerEnrollment + "]";
	}


}
