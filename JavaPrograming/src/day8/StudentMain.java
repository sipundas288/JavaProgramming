package day8;

public class StudentMain {

	public static void main(String[] args) {
		
		
		//Student stu=new Student();
		
		// Approach1: using reference variable
		/*stu.sid=102;
		stu.sname="John";
		stu.grade='A';
		*/
		
		
		//Approach 2: using method
		//stu.setdata(102,"John",'A');
		
		
		//Approach 3: using constructor use for assigning data constructor name should be same as class name
		
		Student stu=new Student (102,"John",'a');
		
		stu.show();
		 
	}

}
