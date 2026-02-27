package inheritance;

public class HierarChild2 extends HierarParent {
	
	public void display1()
	{
		System.out.println("Grade :A");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HierarChild2 p=new HierarChild2();
		p.sum();
		p.display1();

	}

}
