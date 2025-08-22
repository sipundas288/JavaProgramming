package practise;

import java.util.ArrayList;

public class Colletion {
	public static void sum() {
		
	}

	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<String>();
		al.add("gaurav");
		al.add("Sipun");
		al.add("Suraj");
		
		int []arr= {1,0,0,1,0,1};
		int beg=0;
		int end=arr.length-1;
		while(beg<end) {
			if(arr[beg]==0) {
				beg++;
			}
			if(arr[end]==1) {
				end--;
			}
			if(arr[beg]!=0) {
				int temp=arr[beg];
				arr[beg]=arr[end];
				arr[end]=temp;
				beg++;
				end--;
			}
		}

		for(int n:arr) {
			System.out.print(n + " ");
		}
	}
}
