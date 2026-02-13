package stringprogram;

public class bufferbuilder {

	public static void main(String args[]) {
		
		StringBuffer sBuffer=new StringBuffer("This is a string buffer");
		StringBuilder sBuilder=new StringBuilder("This is a string builder");
		
		System.out.println(sBuffer);
		System.out.println(sBuilder);
		
		//1.insert()- to insert a value within the string at a particular area

	    System.out.println(sBuffer.insert(0,"Pre"));
	    System.out.println(sBuffer);
	    
	    //2.append()- add the new string at last
	    System.out.println(sBuilder.append("Append to string"));
	    
	    //3.replace()
	    System.out.println(sBuilder);
	    System.out.println(sBuilder.replace(1, 4, "replacing format"));
	    
	    //delete()
	    System.out.println(sBuilder.delete(0, 4));
	    
	    //reverse()
	    System.out.println(sBuilder.reverse());
	    
	    
	}
}
