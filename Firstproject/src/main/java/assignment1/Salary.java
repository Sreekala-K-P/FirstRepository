package assignment1;

public class Salary extends Allowance {
	
	double totalSalary;
	public void total()
	{
		totalSalary=basic+hra-pf-deduction+bonus;
	}

}
