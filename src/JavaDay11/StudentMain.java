package JavaDay11;

public class StudentMain {

	public static void main(String[] args) {
		//Student stu1=new Student();
		
		//store data in a variables
		
		//1.using object reference variable
		/*stu1.StuId=123;
		stu1.Stuname="Nir";
		stu1.Stugrade="A";
		//stu1.display();*/

		//2.using method
		//stu1.setStudentdata(00, "noto", "b");
		//stu1.display();
		
		//using constructor(class name is same as constructor)can return any value not even void
		Student stu=new Student(101,"niru","a");
		stu.display();
	}

}
