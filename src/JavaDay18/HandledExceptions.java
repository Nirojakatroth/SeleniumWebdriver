package JavaDay18;

import java.util.Scanner;

public class HandledExceptions {

	public static void main(String[] args) {
		System.out.println("Program started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		
		int num=sc.nextInt();
		//Thread.sleep(5000); by right clicking we can ger throws
		
		try {
			System.out.println(100/num);//if we enter 0 num it shows any arthamatic exception
		}
		catch(ArithmeticException e) {
			System.out.println("invalid data");
			
		}
		
		System.out.println("Program executed");
		System.out.println("Program existed");

	}

}
