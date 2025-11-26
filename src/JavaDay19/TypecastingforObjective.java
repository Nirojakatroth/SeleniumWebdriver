package JavaDay19;

class parent
{
	String name="Niru";
	
	void m1() {
		System.out.println("m1 form parent");
	}
}

class child extends parent
{
	int n=20;
	void m2()
	{
		System.out.println("m2 form child");
	}
}
public class TypecastingforObjective {

	public static void main(String[] args) {
		
		/*child c=new child();//we dont the type of data we stored
		System.out.println(c.name);
		c.m1();
		System.out.println(c.n);
		c.m2();*/
		
		/*parent p=new child();	//upcasting we cant access the child variable and methods
		System.out.println(p.name);
		p.m1();
		//System.out.println(p.n);//we cant access
		//p.m2();//we cant access*/
		
		parent p=new parent();
		child c=(child)p; //downcasting it is not possible
		System.out.println(c.name);	
		System.out.println(c.n);
		c.m1();
		c.m2();
	}

}
