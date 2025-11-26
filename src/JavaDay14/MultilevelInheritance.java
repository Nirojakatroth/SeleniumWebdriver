package JavaDay14;

class X
{
	int x=20;
	void display() {
		System.out.println(x);
}
}
class Y extends X
{
	int y=30;
	void show() {
		System.out.println(y);
}}
	class Z extends Y
	{
		int z=40;
		void print() {
			System.out.println(z);
		}
	
}


public class MultilevelInheritance {

	public static void main(String[] args) {
		
		Z obj=new Z();
		
		System.out.println(obj.x);
		System.out.println(obj.y);
		System.out.println(obj.z);
		
		
		obj.display();
		obj.show();
		obj.print();
	}

}
