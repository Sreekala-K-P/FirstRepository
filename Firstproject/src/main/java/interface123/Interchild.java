package interface123;

public class Interchild implements InterParent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InterParent obj=new Interchild();
		obj.display();
		InterParent.display1();
		obj.display2();
		
		System.out.println(a+b);

	}

	@Override
	public void display() {
		
		int no=001;
		String name="Anu";
		
		System.out.println("Number is" +no);
		System.out.println("Name is" +name);
		
	}

}
