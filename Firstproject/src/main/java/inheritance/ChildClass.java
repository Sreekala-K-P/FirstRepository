package inheritance;

public class ChildClass extends SingleParent{
	public void name()
	{
		System.out.println("name");
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildClass a=new ChildClass();
		a.display();
		a.name();

	}

}
