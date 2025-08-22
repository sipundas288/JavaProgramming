package day4;

public class SwitchCase {

	public static void main(String[] args) {
		//We can't use expression only we use value
	
		int weekno=8;
		switch(weekno)
		{
		case 1: System.out.println("Sunday"); break;
		case 2: System.out.println("Monday"); break;
		case 3: System.out.println("Tuesday"); break;
		case 4: System.out.println("Wednessday"); break;
		case 5: System.out.println("Thursday"); break;
		case 6: System.out.println("Friday"); break;
		case 7: System.out.println("Saturday"); break;
		default: System.out.println("Invalid week no"); break;
		
		}

	}

}
