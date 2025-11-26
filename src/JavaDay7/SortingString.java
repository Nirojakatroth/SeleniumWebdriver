package JavaDay7;

import java.util.Arrays;

public class SortingString {

	public static void main(String[] args) {
		//char s[]= {'A','C','B','D','F','E'};
		String s[]= {"Niru","Roja","Aishu"};
		
		System.out.println("Before sorting..");
		System.out.println(Arrays.toString(s));//to print all arrays at a time
		/*for(int value:a) {
			System.out.println(value);
		}*/
		Arrays.sort(s);
		System.out.println("After sorting");
		System.out.println(Arrays.toString(s));
		
	}


	}
