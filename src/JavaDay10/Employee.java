package JavaDay10;

public class Employee {//if main methon is in another another package we need to import it with class name
	
	//variables
	int empId;
	String empname;
	String job;
	int salary;

	//method
	void display() //void which datatype ()no input no output
	{
		System.out.println(empId);
		System.out.println(empname);
		System.out.println(job);
		System.out.println(salary);
		
	}
	public static void main(String[] args) {
		
		Employee emp1=new Employee();//emp1 is the object to access the variables from class
		emp1.empId=123;
		emp1.empname="Niru";
		emp1.job="IT";
		emp1.salary=25000;
		emp1.display(); //System.out.println(emp1.empId);
		
		
		Employee emp2=new Employee();
		emp2.empId=234;
		emp2.empname="roja";
		emp2.job="IT";
		emp2.salary=23400;
		emp2.display();

	}

}
