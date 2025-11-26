package JavaDay12;

public class Adder {
	
	int a=10,b=20;
	
	//4rules in method overloading
	
	void sum() {	//1 method name should be same
		System.out.println(a+b);
	}
	
	void sum(int a,int b) {		//if method name same the parameters should be different
		System.out.println(a+b);
	}
	
	void sum(int a,double b) {	//if parameters same data type should be different
		System.out.println(a+b);
	}
	
	void sum(double a,int b) {	//change the data type order
		System.out.println(a+b);
	}
}
