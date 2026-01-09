package com.synirioBased.blc;

public class Trainer {
	private int trainerId;
	private String trainerName  ;
	private double basicSalary;
	private double hraper;
	private double daper;
	private int batchCount;
	private double perkPerBatch;
	public Trainer(int trainerId, String trainerName, double basicSalary, double hraper, double daper, int batchCount,
			double perkPerBatch) {
		super();
		this.trainerId = trainerId;
		this.trainerName = trainerName;
		this.basicSalary = basicSalary;
		this.hraper = hraper;
		this.daper = daper;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}
	
	public double calculateGrossSalary() 
	{
		return basicSalary+hraper+daper+(batchCount*perkPerBatch);
	}

	@Override
	public String toString() {
		return "Trainer [trainerId=" + trainerId + ", trainerName=" + trainerName + ", basicSalary=" + basicSalary
				+ ", hraper=" + hraper + ", daper=" + daper + ", batchCount=" + batchCount + ", perkPerBatch="
				+ perkPerBatch + "]";
	}
	
}
