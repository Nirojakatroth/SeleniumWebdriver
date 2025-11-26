package JavaDay4;

public class NestedIfcondition {

	public static void main(String[] args) {
		
		if(true) {
			if(true)//trues abc execute false xyz execute
				System.out.println("abc");
			else
				System.out.println("xyz");
		}
		else// first if is false then this else block will execute
			System.out.println(123);

	}

}
