package JavaDay13;

public class Statickeyword {
	static int a=10;
	int b=20;
	
	static void m1() {
		System.out.println("This is a static method");
	}
	void m2() {
		System.out.println("This is a non static method");
	}
	
	//non static methods can access everything directly
	void m() {
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}
	
	public static void main(String[] args) {
		//1.It can directly access the variables and methods without creating any object
		System.out.println(a);
		m1();
		
		//2.: It can directly access the variables and methods with creating any object
		Statickeyword sk=new Statickeyword();
		System.out.println(sk.b);
		sk.m2();
		sk.m();
	}

	/*above main method is we have to create in another class it will give an error so that we have to
	to mention the class name 
	System.out.println(statickeyword.a);
	statickeyword.m1();*/
	
}
