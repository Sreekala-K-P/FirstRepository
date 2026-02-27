package abstraction;

public class AbsChild extends AbsParent{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//abstract class reference creation
		AbsParent obj=new AbsChild();   
		obj.sum();
		System.out.println("Sub value is:" +obj.sub(6,6));
		obj.div();
		
		//we cannot access child class property by creating parent class object or reference
		AbsChild c=new AbsChild();    //child class reference creation
		c.dis();
		//c.sum();     //using with child class object
		
	}
	
	public AbsChild()
	{
		super("akhila");   //invoking parentclass constructor(parameterized)
		System.out.println("this is a nonparameterized constructor1");
	}
	
	public void sum()
	{
		int a=4;
		int b=2;
		int c=a+b;
		System.out.println("sum is " +c);
	}

	@Override
	public int sub(int a, int b) {
		// TODO Auto-generated method stub
		int c=a-b;
		
		return c;
	}
	
	public void dis()
	{
		System.out.println("child class method");
	}
	

}
