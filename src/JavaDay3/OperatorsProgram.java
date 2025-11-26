package JavaDay3;

public class OperatorsProgram {

	public static void main(String[] args) {
		//arthematic operators +,-,*,/,%
		
		int a=50,b=30;
		System.out.println("the sum of a and b is:" +(a+b));
		System.out.println("the subraction of a and b is:" +(a-b));
		System.out.println("Multiplication of a and b is:" +(a*b));
		System.out.println("Division of a and b is:" +(a/b));
		System.out.println("Percentage of a and b is:" +(a%b));
		
		//Relational/comparison operators <,<=,>,>=,==,!= it returns only boolean values
		//boolean res=a<b;
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println(a==b);
		System.out.println(a!=b);
		
		//Logical operators && || ! its returns boolean value(we can use only boolean data type)
		boolean x=true;
		boolean y=false;
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);
		
		//boolean b1=10>20;//valid only the result is false
		boolean b1=10>20;
		boolean b2=10<20;
		System.out.println(b1&&b2);
		
		//logical and relational operators 
		System.out.println((10<20)&&(20>10));
		
	}

}
