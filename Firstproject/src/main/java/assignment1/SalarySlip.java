package assignment1;

public class SalarySlip extends Salary{
	
	public void print()
	{
		System.out.println("basic pay" +basic);
		System.out.println("HRA" +hra);
		System.out.println("PF" +pf);
		System.out.println("Deduction" +deduction);
		System.out.println("Bonus" +bonus);
		System.out.println("TotalSalary" +totalSalary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SalarySlip s=new SalarySlip();
		
		s.getValues();
		s.calcAllowance();
		s.total();
		s.print();

	}

}
