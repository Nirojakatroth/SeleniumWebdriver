package JavaDay7;

import java.util.Arrays;

public class SortingelementsArray {

	public static void main(String[] args) {
		int a[]= {10,20,50,40,30,80};
		
		System.out.println("Before sorting..");
		System.out.println(Arrays.toString(a));//to print all arrays at a time
		/*for(int value:a) {
			System.out.println(value);
		}*/
		Arrays.sort(a);
		System.out.println("After sorting");
		System.out.println(Arrays.toString(a));
		
	}

}
