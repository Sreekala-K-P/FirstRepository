package polymorphism;

public class ChildPoly extends ParentPoly {
	
	public void display()
	{
		super.display();
		System.out.println("good morning");
	}
	public void result(int a) 
	{
		super.result(3);
		System.out.println("result is" +a);
	}

	@Override
	public void flower(String a) {
		// TODO Auto-generated method stub
		super.flower("rose");
		System.out.println(a);
	}
	
	@Override
	public void animal(String a) {
		// TODO Auto-generated method stub
		super.animal("cat");
		System.out.println(a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildPoly a=new ChildPoly();
		a.display();
		a.result(5);
		a.flower("jasmine");
		a.animal("dog");
	}

}
