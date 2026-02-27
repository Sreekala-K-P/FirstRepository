package superkeyword;

public class SuperChild extends SuperParent{
	
	String clr="yellow";
	
	public void display()
	{
		System.out.println(super.clr);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SuperChild obj=new SuperChild();
		System.out.println(obj.clr);
		obj.display();
		
		

	}

}
