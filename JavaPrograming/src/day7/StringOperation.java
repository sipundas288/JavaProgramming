package day7;

public class StringOperation {

	public static void main(String[] args) 
	{
		String s="welcome";
		//String s=new String("welcome");
		
		System.out.println(s);
		
		//lenght of string
		
		System.out.println(s.length()); //7 total number of characters

		//concat() joining string
		
		String s1="welcome";
		String s2="to java";
		String s3="automation";
		
		
		System.out.println(s1+s2);// welcome to java
		
		System.out.println(s1.concat(s2));
		
		System.out.println(s1+s2+s3);
		
		System.out.println(s1.concat(s2).concat(s3));
		
		//trim() - remove right and left side space
		s="       automation               ";
		
		
		
		//String res=s.trim();
		
		System.out.println(s.trim());
		
		System.out.println(s.length());
		
		System.out.println(s.trim().length());
		
		
		//charAt() - returns a single char based on index we passed
		//index count starts from 0
		
		s="welcome";
		
		System.out.println(s.charAt(0));  //w
		System.out.println(s.charAt(3));  //c
		
		//constrain() - returns boolean   true/false
		
		
		System.out.println("wel"); //true
		
		System.out.println(s.contains("wel"));
		
		System.out.println(s.contains("com"));
		System.out.println(s.contains("Wel")); //case sensitive
		
		//equals(),  equalsIgnoreCase() - compare 2 strings
		
		
		s1="WELCOME";
		s2="welcome";
		
		System.out.println(s1.equals(s2));  //false case sensitive 
		System.out.println(s1.equalsIgnoreCase(s2));  //true not case sensitive
		
		//replace() - replace single/multiple characters in a string
		
		s="welcome to selenium automation testing selenium training";
		
				
		System.out.println(s.replace('e', 'x'));
		
		
		System.out.println(s.replace("selenium", "java"));
		
		
		//Substring() - to extract substring from main string
		
		s="welcome";// start index start from 0 and ending index start with 1
		System.out.println(s.substring(2, 5));  //lco
		
		System.out.println(s.substring(0, 6)); //welcome
		
		//split - divide the string into multiple parts using delimeter
		
		s="abc@gmail .com"; //delimeter @ ,
		//s="abc,xyz,mno";
		
		
		String a[]=s.split("@");
		
		//String a[]=s.split("."); // we can't use as delimeter * . $ ? + - there is a separate meaning in jave  
		System.out.println(a[0]);  //abc
		System.out.println(a[1]);
		
		
		//toUpperCase(), toLowerCase()

		
		s="welCOME";
		
		System.out.println(s.toUpperCase());//WELCOME
		System.out.println(s.toLowerCase());//welcome
		
		
		
		
		
		
		
		
		
		
			
		
	}

}
