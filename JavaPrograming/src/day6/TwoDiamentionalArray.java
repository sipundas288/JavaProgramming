package day6;

public class TwoDiamentionalArray {

	public static void main(String[] args) {
		
		
		//declaration
		
		//approach
		
		//int a[][]=new int[3][2]; // all are correct
		//int [][]a=new int[3][2];
		//int []a[]=new int[3][2];
		
		/* a[0][0]=100;
		 a[0][1]=200;
		 
		 a[1][0]=300;
		 a[1][1]=400;
		 
		 a[2][0]=500;
		 a[2][1]=600;*/
		
		//approach2
		
		int a[][]= {{100,200},
					{300,400},
					{500,600}
					};
		
		//length of array
		
		System.out.println(a.length);
		System.out.println(a[0].length);
		
		//read specific value
		
		System.out.println(a[2][0]);  //500
		
		//all the row and all the columns
		
		//reading data from array using classic for loop
		
		
		 for(int r=0;r<a.length;r++) //3
		{
			for(int c=0;c<a[r].length;c++) //2
			{
				System.out.print(a[r][c]+"   "); //100
			}
			System.out.println();
			
			
			//Reading data from 2d array using enhanced for loop
		
					
			for(int x[]:a)
			{
				
				for(int v:x)
				{
					System.out.println(v);
				}
			}
				
		}
		

	}

}
