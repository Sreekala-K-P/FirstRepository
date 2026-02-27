package exceptionnew;

public class ThrowThrows {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		int age=15;
		if(age>18)
		{
			System.out.println("eligible for voting");
		}
		else
		{
			throw new Exception("not eligible");
		}

	}

}
