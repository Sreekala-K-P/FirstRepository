package inheritance;

public class HierarChild1 extends HierarParent {
	
	public void display()
	{
		System.out.println("name is xyz");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HierarChild1 q=new HierarChild1();
		q.sum();
		q.display();

	}

}
