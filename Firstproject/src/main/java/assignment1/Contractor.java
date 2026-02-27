package assignment1;

public class Contractor extends EmployeeSalary{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public double calculatesalary() {
		
		double salary=paymentperhour*8;
		return salary;
	}

}
