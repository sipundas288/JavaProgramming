package day6;

public class SingleDiamentionalArray {

	public static void main(String[] args) 
	
	{
		
		
		//Declaration
		
		//approach1
		
		/*int a[]=new int[5]; //declare
		
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=500;
		a[4]=600;*/
		
		//approach2
		
		//int a[]= {100,200,300,400,500,600,700};
		int []a= {100,200,300,400,500,600,700};
		
		// size of an array
		
		System.out.println(a.length); //6
		
		//grt single value from array
		
		System.out.println(a[3]);
		
		//get all the value from array
		
		
			//System.out.println(Arrays.toString(a));  // java.util package
		//Get all the values from array
		
		//for(int i=0;i<=6;i++)
		/*for(int i=0;i<a.length;i++)
			
		{
			System.out.println(a[i]);
		}*/
		
		// Reading data from arrays using enhanced for loop
		
		for(int x:a)
		{
			System.out.println(x);
		}
		
		
	}

}
