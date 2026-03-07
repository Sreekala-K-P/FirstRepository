package collection;

import java.util.ArrayList;
import java.util.List;

public class ListTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> li=new ArrayList<String>();
		System.out.println("list is" +li);
		
		//to add elements in the list
		
		li.add("Good");
		li.add("morning");
		li.add("Good");
		li.add(null);
		
		System.out.println("adding list" +li);
		
		//indexOf - to return the particular elements
		System.out.println("index of element is" +li.indexOf("Good"));
		
		//lastindexOf -to return the last elements
		System.out.println("last index of a repeated elements" +li.lastIndexOf("Good"));
		
		//remove()
		System.out.println("to remove" +li.remove("morning"));
		//System.out.println(li.add(2));
		
		System.out.println("removed list is" +li);
		
		//get() -to retrieve te elements based on index based
		System.out.println(li.get(1));
		
		//contains() -to check whether the objects is present in the list.
		
		System.out.println("Present element" +li.contains("good"));
		System.out.println("Present element" +li.contains("morning"));
		
		//size()
		System.out.println("length of the list" +li.size());
		
		//isEmpty()
		System.out.println("empty or not"+li.isEmpty());
		
		//
		for(int i=0;i<li.size();i++)
		{
			System.out.println(li.get(i));
		}
		
		//foreach - generic
		for(String a:li)
		{
			System.out.println(a);
		}
		
		
	}
	
	
	
	

}
