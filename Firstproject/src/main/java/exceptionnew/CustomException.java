package exceptionnew;

public class CustomException {

	public static void main(String[] args) throws VotingException {
		// TODO Auto-generated method stub
		
		int age=15;
		if(age>18)
		{
			System.out.println("eligible");
		}
		else
		{
			throw new VotingException("not eligible");
		}

	}

}

//Exception in thread "main" exceptionnew.VotingException: not eligible
//at exceptionnew.CustomException.main(CustomException.java:15)
