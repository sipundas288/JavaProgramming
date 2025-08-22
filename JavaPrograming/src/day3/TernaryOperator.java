package day3;

public class TernaryOperator {

	public static void main(String[] args)
	{
		
		//Conditional/ternary operator ?:
		//use for checking the condition
		
		// var=exp ? result1 : result2;
		
		int a=200, b=100;
		
		//int x=a>b ? a : b;
		int x=a<b ? a : b;
		System.out.println(x);
		
		//x=(1==2) ? 100 : 200;
		System.out.println(x);
		
		//example5
		
		int age=20;
		
		String res= (age>=18) ? "Eligible for vote" : "Not eligible for vote";
		System.out.println(res);
		
	}
	
	

}
