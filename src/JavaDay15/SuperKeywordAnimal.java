package JavaDay15;

public class SuperKeywordAnimal {
	String colour="white";


void eat() {
	System.out.println("Food");
}
}

class dog extends SuperKeywordAnimal{
	String colour="black";
void display() {
	//System.out.println(colour);//it will give the child colour result
	System.out.println(super.colour);//it will give parent colour result
}

void eat() {//invoke the immediate parent class method variable
	//System.out.println("Food");
	super.eat();
}


	public static void main(String[] args) {
		dog obj=new dog();
		obj.display();
		obj.eat();
	}

}
