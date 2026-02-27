package inheritance;

public class Child extends Intermediate {
	
	public void display2()
	{
		System.out.println("ggg");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Child x=new Child();
		x.display();
		x.display1();
		x.display2();

	}

}
