package JavaDay16;

public class I1andI2inChildclass implements I1, I2{
	
	public void m1() {
		System.out.println(x);
	}
	public void m2() {
		System.out.println("z");
	}

	public static void main(String[] args) {
		I1andI2inChildclass c1=new I1andI2inChildclass();
		c1.m1();
		c1.m2();

	}

}
