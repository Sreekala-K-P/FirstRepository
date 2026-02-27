package interface123;

public interface InterParent {
	
	public static final int a=5;
	int b=2;
	
	
	public abstract void display();
	
	public static void display1()
	{
		System.out.println("Hello static ");
	}
	default void display2()
	{
		//a=5;   The final field InterParent.a cannot be assigned
		//b=4;   The final field InterParent.b cannot be assigned
		System.out.println("Hello default");
	}
	

}
