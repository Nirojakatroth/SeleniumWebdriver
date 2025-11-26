package JavaDay13;

public class Thiskeyword {
	
	int x,y;		//class variables
	
	/*Thiskeyword(int a, int b){ 
		x=a;
		y=b;
	}*/	
	
	//this keyword in constructor
	/*Thiskeyword(int x, int y){ //local variables if both class and local variables same then use this keyword
		this.x=x;
		this.y=y;
	}*/
	
	//this keyword in method
	void setdata(int a,int b) {
		x=a;
		y=b;
	}
	
	void display() {	//method to print that data
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main(String[] args) {
		
		//Thiskeyword th=new Thiskeyword(100,200);//constructor
		Thiskeyword th=new Thiskeyword();
		th.setdata(100, 200);
		th.display();
		

	}

}
