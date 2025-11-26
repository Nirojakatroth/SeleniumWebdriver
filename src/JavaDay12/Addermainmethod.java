package JavaDay12;

public class Addermainmethod {

	public static void main(String[] args) {
		Adder a=new Adder();
		a.sum();
		a.sum(100, 200);
		a.sum(100, 200.6);
		a.sum(200.6, 100);

	}

}
