package das17;

public class DataConvertion {

	public static void main(String[] args) {
	
		// Scenario 1: String ---> int, double, bool,char (Not possible)
		//Sreing to ----->
		//String s="welcome"; // cannot convert to number
		
		
		/*String s1="10";
		String s2="20";
		
		
		int sun=Integer.parseInt(s1)+Integer.parseInt(s2);
		System.out.println()Sum;*/
		
		
		//String -->double
		/*String s1="10.5";
		String s2="5.15";
		
		Double sum=Double.parseDouble(s2)+Double.parseDouble(s2);
		*/
		
		
		//String-->boolean
		/*String s="true";
		
		Boolean boolvalue=Boolean.parseBoolean(s);
		
		//String--> Char--- cannaot possible
		String s="A";
		*/
		
		//Scenario 2: int, double,bool, char ---->String
		
		
		/*int x=100;
		String s=String.valueOf(x);
		
		double d=10.5;
		String s1=String.valueOf(d);
		
		boolean b=true;
		String s3=String.valueOf(b);
		
		Char c="A";
		String s4=String.valueOf(c);
		
		
		//int ----double
		/*int x=10;
		double d=x;
		System.out.println(d); //10.0 
		*/
		
		//double ---int
		double d=10.5;
		int x=(int)d;
		System.out.println(x); //10
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
