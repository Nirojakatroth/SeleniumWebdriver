package JavaDay19;

//Up casting/widening- converting data from smaller to heigher
//int--> long
//float--> double

//down casting- converting larger to smaller data type
//long--> int
//double-->float

public class TypeCastingforPrimitivedatatypes {

	public static void main(String[] args) {
		// upcasting
		int intvalue=200;
		long longvalue=intvalue;
		System.out.println(longvalue);
		
		float floatvalue=20.3f;
		double doublevalue=floatvalue;
		System.out.println(doublevalue);
		
		//downcasting
		long longvaluee=100000;
		int intvaluee=(int)longvalue;
		System.out.println(intvaluee);
		
		double doublevaluee=255.22d;
		float floatvaluee=(float)doublevalue;
		System.out.println(floatvaluee);

	}

}
