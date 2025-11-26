package JavaDay15;

class ABC{
	void m1(int a) {
		System.out.println(a);
	}
	
	void m2(int b) {
		System.out.println(b);
	}
	
}

class XYZ extends ABC {		//only 3methods are there because we are re writing the m2 method
	void m1(int a) {
		System.out.println(a*a);	//Overriding (only we are changing the implementation)
	}
	
	void m2(int a, int b) {
		System.out.println(a+b);	//Overloading(changing the parameters and implementation)
	}
}

public class OverloadingOverriding {

	public static void main(String[] args) {
		XYZ diff=new XYZ();
		diff.m1(200);
		diff.m2(500);
		diff.m2(200, 300);
		
		

	}

}
