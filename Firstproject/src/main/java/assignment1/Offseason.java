package assignment1;

public class Offseason extends Onseason {
	
	double Discount;
	public void discount(double price)
	{
		Discount=price-(price*0.15);
		System.out.println("Offseason price after 15% discount:" +Discount);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Offseason f=new Offseason();
		f.discount(2000);
		Onseason n=new Onseason();
		n.discount(10000);

	}

}
