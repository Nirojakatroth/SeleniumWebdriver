package JavaDay5;

public class ForLoopProgram {

	public static void main(String[] args) {
		//1...10 print
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
		
		//hello 10times
		for(int a=1;a<=10;a++) {
			System.out.println("Hello");
		}
		
		//even num between 1-10
		for(int b=2;b<=10;b=b+2) {
			if(b%2==0) {
				System.out.println(b);
			}
			
		//even from 1 to 10
			/*for(int c=1;c<=10;c++) {
				if(c%2==0) {
					System.out.println(c +"even");
				}
				else {
					System.out.println(c +"odd");
					
				}*/
		//decending order from 10-1
			for(int d=10;d>=1;d--) {
				System.out.println(d);
			}
		}
			
	}
	}