package stringprogram;

public class StringTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//string literal
		String s="good morning friends";
		
		//string with new keyword
		String s1=new String("hello world");
		
		System.out.println(s);
		System.out.println(s1);
		
		//charAt() -to return the character of the string based on index position 
		
		System.out.println(s.charAt(1));

		//length() -to return size of the string
		System.out.println(s.length());
		
		//concat method- to add new string in to the present string
		System.out.println(s.concat(s1).concat("this is a string concat"));
		System.out.println(s);
		
		//contains method - to check whether a character/word is present it return true else it return false 
		
		System.out.println(s.contains("morning"));
		System.out.println(s.contains(s1));
		
		//isEmpty - to check whether the string is empty or not
		
		System.out.println(s.isEmpty());
		String d="";
		System.out.println(d.isEmpty());
		
		//valueOf method- to covert any data type to string conversion
		int x=10;
		System.out.println(String.valueOf(x)); 
		
		
		String t="java program";
		String u="JAVA Program";
		String y="java program";
		
		//equals method to check whether a string is equal or not/equal to compare the value of method
		System.out.println(t.equals(y));
		System.out.println(t.equals(u));	
		
		//equalsIgnoreCase
		System.out.println(t.equalsIgnoreCase(u));
		
		String p=new String("JAVA Program");
		String q=new String("JAVA Program");
		System.out.println(u.equals(p));
		
		System.out.println(s1.equals(p));//equals method is used to compare the value of the objects
		System.out.println(t==y);
		System.out.println(t==p); //equal operator is used to compare the object references meaning it check if two variables point to the same memory location
	
		System.out.println(p==q);
		
		//toUpperCase method - convert small letter to capital letter
		System.out.println(y.toUpperCase());
		
		//toLowerCase method -convert capital letter to small letter
		
		System.out.println(q.toLowerCase());
		
		//trim method - remove the leading and trailing spaces(starting & ending) in the string 
		
		String k="     This is trim test    ";
		
		System.out.println(k.trim());
		
		//subString - to extract the part of the string
		System.out.println(q.substring(2));
		System.out.println(q.substring(3, 6));
		
		
	}
	

}
