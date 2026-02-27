package abstraction;

public abstract class AbsParent {
	
	public AbsParent()
	{
		System.out.println("it's a non parameterized constructor");
	}
	
	//parameterized constructor creation
	public AbsParent(String name)
	{
		System.out.println("name is" +name);
	}
	
	public abstract void sum();
	
	public abstract int sub(int a,int b);
	
	public void div()
	{
		int a=20;
		int b=5;
		int c=a/b;
		System.out.println("division is"+c);
	}

}
