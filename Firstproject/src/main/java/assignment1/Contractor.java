package assignment1;

public class Contractor extends EmployeeSalary{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmployeeSalary e=new Contractor();
		System.out.println("Total Salary of the employee:" +e.calculatesalary(2000,6));
		
		System.out.println("Fulltime employee salary" +e.FullTimeEmployee(2000));

	}

	@Override
	public double calculatesalary(double paymentperhour,int workinghour) {
		
		double salary=paymentperhour*workinghour;
		return salary;
	}

	@Override
	public double FullTimeEmployee(double paymentperhour) {
		
		double fullsalary=paymentperhour*8;
		return fullsalary;
	}

}
