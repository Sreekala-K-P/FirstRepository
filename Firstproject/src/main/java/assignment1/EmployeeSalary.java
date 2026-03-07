package assignment1;

public abstract class EmployeeSalary {
	
	String name;
	double paymentperhour;
	int workinghour;
	
	public abstract double calculatesalary(double salary,int workinghour);
	
	public abstract double FullTimeEmployee(double paymentperhour);
	
}
