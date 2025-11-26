package JavaDay11;

public class Student {
	
	int StuId;
	String Stuname;
	String Stugrade;
	
	void display() {
		System.out.println(StuId+" "+Stuname+" "+Stugrade);

}
	/*void setStudentdata(int id,String name,String grade) {
		StuId=id;
		Stuname=name;
		Stugrade=grade;
	}*/
	
	Student(int id,String name,String grade) {
		StuId=id;
		Stuname=name;
		Stugrade=grade;
		
	}
}
