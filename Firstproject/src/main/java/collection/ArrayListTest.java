package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> ar=new ArrayList<String>();
		
		ar.add("red");
		ar.add("blue");
		ar.add("white");
		ar.add("pink");
		ar.add(null);
		System.out.println("elements" +ar);
		
		//new list
		ArrayList<String> mn=new ArrayList<String>();
		mn.add("car");
		mn.add("bus");
		mn.add("bike");
		mn.add("cycle");
		System.out.println("elements is" +mn);
		
		//addAll()-combine two list 
		System.out.println("add elements" +ar.addAll(mn));
		System.out.println("ar elements is" +ar);
		
		//containsAll()-
		System.out.println("list is" +ar.containsAll(mn));
		System.out.println("list is" +mn.containsAll(ar));
		
		//iterator()
		Iterator<String> i=ar.iterator();
		System.out.println(i);
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		i.remove();
		System.out.println("updated list" +ar);

	}

}
