package practise;

import java.util.HashMap;

public class aug24 {
public static void main(String[] args) {
	String st="kmjnhbg";
	try {
	int a=9/0;
	System.out.println(a);
	}
	catch(Exception e) {
		System.out.println("we cant divide a number by 0");
	}
	//System.out.println(st.charAt(7));
	int []arr=new int [4];
	System.out.println(arr[0]/2);
	
//	{name:"Sipun",state:"Orisa"};
	HashMap<String, String>hm=new HashMap<String, String>();
	hm.put("name","Sipun");
	hm.put("state","Odisa");
	for(String str: hm.keySet()) {
		if(hm.get(str).equals("Sipun")) {
			System.out.println("yes");
		}
	}

	
	
	// Exeption handling 
	//Run Time exeption aarithmatic exception null pointer exception, Index out of bount exeption
	//Compile time
}
}
