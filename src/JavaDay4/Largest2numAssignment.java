package JavaDay4;

public class Largest2numAssignment {
	public static void main(String[] args) {
		int a=10,b=20;
		if(a>b)
			System.out.println("a is greater then b");
		else
			System.out.println("b is greater then a");
		
		//ternary operator(Variable=exp? result1:result2;)   
		int x=(a>b) ? a: b;//If expression is true the a value will store into variable
		System.out.println("b is greater then a:" +b);
	}

}
