package JavaDay17;

public class Datatypesconversationmethods {

	public static void main(String[] args) {
		
		//string --> int
		
		String s="welcome";	//we can't convert to numeric
		
		String s1="10";
		String s2="20";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		
		//string --> double
		String m1="10.2";
		String m2="20.3";
		System.out.println(Double.parseDouble(m1)+Double.parseDouble(m2));
		
		//string to boolean
		String n="False";	//other than true any staring is ther it will pass false output
		System.out.println(Boolean.parseBoolean(n));
		
		//string to chat not possible
		
		//int,double,bool,chat --->String
		
		int a =20;
		double d=20.3;
		boolean bool=true;
		char c='A';
		
		String st=String.valueOf(a);
		System.out.println(st);
		
		st=String.valueOf(d);	//st means we are string value stored into st so we are using st directly
		System.out.println(st);
		
		st=String.valueOf(bool);
		System.out.println(st);
		
		st=String.valueOf(c);
		System.out.println(st);
				
		
	}

}
