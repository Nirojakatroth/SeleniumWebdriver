package JavaDay15;

class Roja{
	
	 void m1() {
		System.out.println("hii");
	}
}

class Niru extends Roja {	
	@Override
	void m1() {
		System.out.println("hello");
	}
}
public class FinalkeywordMethods {

	public static void main(String[] args) {
		Niru obj=new Niru();
		
		obj.m1();

	}

}
