package assignment1;

public class Address {
	
	String address;
	Student ref1;
	
	public Address(String address,Student ref1)
	{
		this.address=address;
		this.ref1=ref1;
	}
	public void display()
	{
		System.out.println("Student Roll number:" +ref1.rollno);
		System.out.println("Student name:" +ref1.name);
		System.out.println("Student address:" +address);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s=new Student(10,"Akhila");
		Address a=new Address("Kakkanad,Kochi,Ernakulam",s);
		a.display();
				

	}

}
