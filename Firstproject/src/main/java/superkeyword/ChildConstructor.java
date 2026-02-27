package superkeyword;

public class ChildConstructor extends ParentConstructor{
	
	public ChildConstructor()
	{
		super();
		//this(5);
		System.out.println("Hi constructor");
	}
	
	public ChildConstructor(int a)
	{
		super(4);
		System.out.println(a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildConstructor obj=new ChildConstructor();
		//ParentConstructor obj1=new ParentConstructor();
		ChildConstructor obj2=new ChildConstructor(10);

	}

}
