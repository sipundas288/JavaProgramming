package day7;

public class StringComparisons {

	public static void main(String[] args) {

		/*String s1="welcome";
		
		String s2="welcome";
		
		System.out.println(s1=s2);  //true 
		System.out.println(s1.equals(s2)); // true*/
		
		
		
		//case 1
		/*
		String s1=new String("welcome");
		String s2=new String("welcome");
		
		System.out.println(s1==s2);  //false compare the objects 
		System.out.println(s1.equals(s2)); // true compare the value of the object
		*/
		
		
		//case 3
		
		String s1="abc";
		String s2=new String("abc");
		String s3=s2;
		
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		
		System.out.println(s1==s2);  //false
		System.out.println(s1.equals(s2)); //true
		
		System.out.println(s2==s3);
		System.out.println(s2.equals(s3));
		
		
	}

}
