package exceptionnew;

public class ParentException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
		int a=6;
		int b=0;
		int c=a/b;
		System.out.println("div value" +c);
		}
		catch(ArithmeticException ab)
		{
			System.out.println("exception handled");
		}
		finally
		{
			System.out.println("imp code");
		}
		
		System.out.println("outside");
		
		try
		{
		String a[]= {"ddd","fff","ggg"};
		System.out.println(a[3]);
		}
		catch(Exception ar)
		{
			System.out.println("exception handled by array index");
		}
		
		/*String b=null;
		System.out.println(b.length());*/
		
		

	}

}
