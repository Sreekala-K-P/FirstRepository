package assignment1;

public class AtmBank {
	private int pin;
	
	public void setPin()
	{
		this.pin=pin;
	}
	public int getPin()
	{
		return pin;
	}
	public void validatePin(int pin)
	{
		if(pin==1001 || pin==1234 || pin==1212)
		{
			System.out.println("amount successfully withdraw with pin" +pin);
		}
		else
		{
			System.out.println("invalid pin"+pin);
		}
	} 
	

}
