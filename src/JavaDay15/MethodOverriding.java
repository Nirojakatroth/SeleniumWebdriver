package JavaDay15;

class Add{
	int a;
	void m1() {
		System.out.println(a=20);
	}
	
}
class added extends Add{
	@Override
	void m1() {
		System.out.println(a=400);
		
	}
	
}

public class MethodOverriding {

	public static void main(String[] args) {
		added a=new added();
		a.m1();
		
		

	}

}
