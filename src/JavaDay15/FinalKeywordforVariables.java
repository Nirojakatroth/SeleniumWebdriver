package JavaDay15;

class hello{
	
	final int x=200;
}


public class FinalKeywordforVariables {

	public static void main(String[] args) {
		
		hello obj=new hello();
		//obj.x=400;//we cant change it after applying final keyword 
		
		System.out.println(obj.x);
	}

}
