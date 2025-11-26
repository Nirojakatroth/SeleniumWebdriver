package JavaDay3;

public class TernaryOperator {

	public static void main(String[] args) {
		//EX1 Variable=exp? result1:result2; 
		int a=100,b=200;
		
		int x=(a>b) ? a: b;//If expression is true the 1 value will store into variable
		System.out.println(x);
		
		int y=(a<b) ? a: b;//If expression is false the b value will store into variable
		System.out.println(y);
		
		//EX2
		int z=(1==1) ? 100: 200;
		System.out.println(z);//100
		
		//EX3
		int c=(1==2) ? 100: 200;
		System.out.println(c);//200
		
		//person is elgible for vote or not
		
		int personage=20;
		String resultt=(personage>=18)? "Elgible" : "Not Elgible";
		System.out.println(resultt);
	}

}
