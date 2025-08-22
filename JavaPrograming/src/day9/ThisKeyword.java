package day9;

public class ThisKeyword {
	
	int x,y;   //instance variables/class variables
	
	/*void setdata(int x, int y)  //local variable/method variables
	
	{
		this.x=x;
		this.y=y; */
	
	ThisKeyword(int x, int y)
	{
		this.x=x;
		this.y=y;
	}
		
	
	
	void display()
	{
		System.out.println(x);
		System.out.println(y);
		
	}
	public static void main(String[] args) {
		
		//ThisKeyword th=new ThisKeyword();
		
		ThisKeyword th=new ThisKeyword(10,20);
		
		//th.setdata(10, 20);
		th.display();
		
		

	}

}
