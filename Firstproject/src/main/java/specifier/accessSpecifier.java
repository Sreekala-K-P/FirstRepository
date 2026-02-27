package specifier;

public class accessSpecifier {

	public void pubmethod()
	{
		System.out.println("this is a public method");
	}
	private void privmethod()
	{
		System.out.println("this is a private method");
	}
	void defmethod()
	{
		System.out.println("this is a default method");
	}
	protected void promethod()
	{
		System.out.println("this is a protected method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		accessSpecifier a=new accessSpecifier();
		a.pubmethod();
		a.privmethod();
		a.promethod();
		a.defmethod();
	}

}
