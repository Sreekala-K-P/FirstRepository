package encapsulation;

public class EasyChild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EasyParent p=new EasyParent();
		p.setUserid(101);
		System.out.println("User Id is:" +p.getUserid());
		
		p.setUsername("arya");
		System.out.println("User name is:" +p.getUsername());
		

	}

}
