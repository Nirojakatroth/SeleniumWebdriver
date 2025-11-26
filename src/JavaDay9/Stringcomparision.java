package JavaDay9;

public class Stringcomparision {

	public static void main(String[] args) {
		//case 1
		String s1="hello";
		String s2="hello";
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		//case2
		String s3=new String("welcome");
		String s4=new String("welcome");
		System.out.println(s3);
		System.out.println(s4);
		
		System.out.println(s3==s4);//false to compare 2objects
		System.out.println(s3.equals(s4)); //true //to compare values of object
	}

}
