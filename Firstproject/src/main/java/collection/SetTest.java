package collection;

import java.util.HashSet;
import java.util.Set;

public class SetTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//set method is not ordered
		Set<String> s=new HashSet<String>();
		
		s.add("aaa");
		s.add("bbb");
		s.add("ccc");
		s.add("ddd");
		System.out.println(s);
		
		//Used methods
		//add()
		//addAll()
		//size()
		
		s.remove("ddd");
		System.out.println(s);
		
		//clear()
		s.clear();
		System.out.println("cleared elements"+s);

	}

}
