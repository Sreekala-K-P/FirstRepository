package aggregation;

public class ChildA {
	
	String details;
	int amount;
	ParentA ref1;

	public ChildA(String details,int amount,ParentA ref1)
	{
		this.details=details;
		this.amount=amount;
		this.ref1=ref1;
		
	}
	public void display()
	{
		System.out.println("Details:" +details);
		System.out.println("Amount:" +amount);
		System.out.println(ref1.animal);
		System.out.println(ref1.age);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ParentA obj1=new ParentA("dog",3);
		
		ChildA obj=new ChildA("hhhhsdf",5000,obj1);
		obj.display();

	}

}
