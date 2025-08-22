package array;

import java.util.Scanner;

public class Demo3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		boolean[] b= new boolean[size];
		
		System.out.println("Enter the values");
		for(int i=0; i<b.length;i++){
			b[i]=sc.nextBoolean();
		}
		
		System.out.println("----------------");
		
		for(int i=0; i<b.length;i++) {
			System.out.println(b[i]);
		}
		
	
	}

}
