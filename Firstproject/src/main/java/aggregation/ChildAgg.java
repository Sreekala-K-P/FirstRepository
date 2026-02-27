package aggregation;

public class ChildAgg {
	
	String grade;
	int rollno;
	ParentAgg ref;
	
	public ChildAgg(String grade,int rollno,ParentAgg ref) {
		
		this.grade=grade;
		this.rollno=rollno;
		this.ref=ref;
		
	}
	public void display()
	{
		System.out.println("Grade:" +grade);
		System.out.println("Rollnumber" +rollno);
		System.out.println(ref.name +ref.mark);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ParentAgg p=new ParentAgg(80,"anu");
		
		ChildAgg obj=new ChildAgg("A",03,p);
		obj.display();

	}

}
