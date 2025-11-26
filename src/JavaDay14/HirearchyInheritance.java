package JavaDay14;

class parent{
	void display(int n) {
		System.out.println(n);
	}
}

class child1 extends parent{
	void m1(int m) {
		System.out.println(m);
	}
}

class child2 extends parent{
	void m2(int o) {
		System.out.println(o);
	}
}
public class HirearchyInheritance {

	public static void main(String[] args) {
		
		child1 ch=new child1();//child 1 extend parent so we have to create child1
		ch.display(200);
		ch.m1(200);
		
		child2 chh=new child2();//because the we not extend the child1
		
		chh.display(3000);
		chh.m2(4000);
	}

}
