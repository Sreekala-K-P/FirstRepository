package assignment1;

public class HDFC implements RBI{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RBI cus=new HDFC();
		System.out.println("Final amount of the customer" +cus.recurringDeposit(10000,3));
		
	}

	@Override
	public double recurringDeposit(double amount, int duration) {
		
		System.out.println("Deposit amount" +amount);
		System.out.println("Duration of the amount" +duration);
		
		double FinalAmount=amount+(amount*interestrate*duration)/100;
		return FinalAmount;
		
	}
	
}
