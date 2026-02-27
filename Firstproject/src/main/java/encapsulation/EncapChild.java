package encapsulation;

public class EncapChild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EncapParent e=new EncapParent();
		e.setMark(40);
		System.out.println("Mark is:" +e.getMark());
		
		e.setName("anila");
		System.out.println("Name is:" +e.getName());

	}

}
