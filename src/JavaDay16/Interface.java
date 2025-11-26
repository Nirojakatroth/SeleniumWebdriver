package JavaDay16;

interface demo{
	//interface allows 2 keywords
	int height=20; //final and static keywords
	int width=30;	//final and static keywords
	
	
	//interface allows 3methods
	
	void circle();		//abstarct class
	
	default void square() {		//default method
		System.out.println("hii");
	}
	
	static void rectangle() {		//static method
		System.out.println("Rectangle");
	}
}


public class Interface implements demo{
	
	public void circle() {		//we have to specify public to implement abstract
		System.out.println("Abstart method");
	}

	public static void main(String[] args) {
		
		Interface inf=new Interface();
		inf.circle();
		inf.square();
		demo.rectangle();//static method can direct access from interface
		
		
		//demo infa=new Interface();
		//infa.circle();
		//infa.square();
		//demo.rectangle();//static method can direct access from interface
		
	}

}
