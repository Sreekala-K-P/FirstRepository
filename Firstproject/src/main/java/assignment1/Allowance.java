package assignment1;

public class Allowance extends Employee {
	
	double hra,pf;
	
	public void calcAllowance()
	{
		hra=0.05*basic;
		pf=0.20*basic;
	}

}
