package JavaDay5;

public class While1to10 {

	public static void main(String[] args) {
		//print 1-10
		int i = 1;
		while(i <= 10) {
			System.out.println(i);
			i = i + 1;
		}
		//EX2 print hello 10 times
		int a=1;
		while(a<=10) {
			System.out.println("Hello");
			a++;
		}
		
		//print even num between 1 to 10
		int b=2;
		while(b<=10) {
			System.out.println(b);
			b=b+2;
		}
		
		//print even numbers from 1 to 10
		int c=1;
		while(c<=10) {
			if(c%2==0)
				System.out.println(c);
				c++;}
				
		//print even and odd num between 1 to 10
		int d=1;
		while(d<=10) {
			if(d%2==0) {
				System.out.println(d + "Even");
				
			}
			else {
				System.out.println(d + "odd");}
			d++;
				
			}
		
		//print decending order from 10 to 1
		int e=10;
		while(e>=1) {
			System.out.println(e);
			--e;
		}
		}
}
