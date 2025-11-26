package JavaDay14;
	
	class A
	{
		int a=20;
		void display() {
			System.out.println(a);
	}
}
	class B extends A
	{
		int b=30;
		void show() {
			System.out.println(b);
	}
}
	public class SingleInheritance {
		
	public static void main(String[] args) {
		//SingleInheritance single=new SingleInheritance();
		B obj=new B();
		System.out.println(obj.a);
		System.out.println(obj.b);
		
		obj.display();
		obj.show();

	}

}
