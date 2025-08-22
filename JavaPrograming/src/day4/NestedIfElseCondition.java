package day4;

public class NestedIfElseCondition {

	public static void main(String[] args) 
	{
		Boolean flag=false;
		if(flag) //true
		{
			if(flag)
			{
				System.out.println("123");
			}
			else
			{
				System.out.println("abc");
			}
			
		}
		else
		{
			if(!flag)
			{
				System.out.println("xyz");
			}
			
		}
	}

}
