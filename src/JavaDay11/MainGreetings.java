package JavaDay11;

public class MainGreetings {

	public static void main(String[] args) {
		
		Greetings gre=new Greetings();
		gre.m1();//1
		String s=gre.m2();//2
		System.out.println(s);
		gre.m3("Niru");//3
		String n=gre.m4("Niruu");
		System.out.println(n);

	}

}
