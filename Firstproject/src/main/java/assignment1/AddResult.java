package assignment1;

public class AddResult extends Addition {
	
	public AddResult(int a,int b)
	{
		super(a,b);
	}
	
	public void result()
	{
		int r=super.sum();
		System.out.println("addition result is" +r);
		if(r%10==0)
		{
			System.out.println("result is divisible by 10");
		}
		else
		{
			System.out.println("result is not divisible by 10");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AddResult obj=new AddResult(20,20);
		obj.result();;
		

	}

}
