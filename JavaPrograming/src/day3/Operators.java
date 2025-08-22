package day3;

public class Operators {

	public static void main(String[] args) 
	{
		//Arithmetic operators +-*/
		
		
		int a=20, b=10;
		System.out.println("Sum of a and b:"+(a+b));
		System.out.println("Diff of a and b:"+(a-b));
		System.out.println("Multiplication of a and b:"+(a*b));
		System.out.println("Divison of a and b:"+(a/b));
		System.out.println("Modulo division of a and b:"+(a%b));//return reminder
	
		
		
		//Relational and comparison operators > >= < >= != == 
		//freturn true/false (boolean)
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println("b value change to 20");
		
		b=20;
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		
		System.out.println(a!=b);
		System.out.println(a==b);
		
		
		
		
		// logical operators && || !
		//works between 2 or more boolean values
		//returns true/false
		
		
		boolean x=true;
		boolean y=false;
		
		System.out.println(x && y);
		System.out.println(x || y);
		System.out.println(!x);
		
		
		boolean b1=10>20;
		boolean b2=20>10;
		
		
		System.out.println(b1 && b2);
		System.out.println(b1 || b2);
		
	

		
		
	}

}
