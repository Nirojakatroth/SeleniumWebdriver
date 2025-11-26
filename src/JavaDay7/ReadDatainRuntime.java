package JavaDay7;

import java.util.Scanner;

public class ReadDatainRuntime {

	public static void main(String[] args) {
		//int num=20; HARD CODED VALUE
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number");
		int num=sc.nextInt(); 	
		
		//for decimal num
		//double num=sc.nextdouble();
		
		//for string
		// String variablename=sc.next();
		System.out.println("Given number is:" +num);
		
	}

}
