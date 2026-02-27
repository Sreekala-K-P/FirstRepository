package superkeyword;

public class ChildClassMethod extends ParentClassMethod{
	
	public void display()
	{
		System.out.println("good morning");
		
		super.command();
		super.display1();	
	}
	
	public void display1()
	{
		String name="www";
		System.out.println(name);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildClassMethod obj=new ChildClassMethod();
		obj.display();
		obj.display1();

	}

}
