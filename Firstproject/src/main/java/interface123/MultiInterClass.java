package interface123;

public class MultiInterClass implements MultiParentInter2,MultiParentInter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MultiInterClass obj=new MultiInterClass();
		obj.display();
		obj.display1();
		obj.dis();

	}

	@Override
	public void display() {
		int a=1;
		int b=2;
		int c=a+b;
		System.out.println("sum is" +c);
		
	}

	@Override
	public void display1() {
		
		int x=2;
		int y=2;
		int z=x-y;
		System.out.println("sub is" +z);
		
		
	}

	@Override
	public void dis() {
		
		System.out.println("This is the first print ");
		System.out.println("this is the second print");
		
	}

}
