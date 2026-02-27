package finalkeyword;

public class finalVariable {
	
	public final void display()
	{
		System.out.println("hi final keyword");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final int a=3;
		//a=5;    //Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
		        //The final local variable a cannot be assigned. It must be blank and not using a compound assignment

		       //at finalkeyword.finalVariable.main(finalVariable.java:8)

		int b=9;
		b=6;
	}

}
