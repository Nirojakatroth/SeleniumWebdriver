package JavaDay20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Hashsetdemo {

	public static void main(String[] args) {
		
		// declaration allow hetrogenious data
		HashSet myset=new HashSet();
		//Set myset=new HashSet();
		
		//allow only homogenious data
		//HashSet<Integer> myset=new HashSet<Integer>();
		
		//adding elements in set interface
		
		myset.add(200);
		myset.add(null);
		myset.add("niruu");
		myset.add(200);
		myset.add(null);
		myset.add('a');
		
		System.out.println(myset);	//[null, a, 200, niruu]
		
		//remove element
		myset.remove(null);
		System.out.println(myset);	//[a, 200, niruu]
		
		//size of hashset
		System.out.println(myset.size());
		
		//**INSERTING AN ELEMENT --> not possible
		//myset.add(500);
		//System.out.println(myset);		//[a, 500, 200, niruu]
		//**access specific elemet is also not possible
		//convert hashset to arraylist
		ArrayList al=new ArrayList(myset);
		System.out.println(al);	//[a, 200, niruu]
		System.out.println(al.get(2));
		
		//reading all elements for each loop
		/*for(Object x:myset) {
			System.out.println(x);
		}*/
		
		// if we dont the how many objects are present
		Iterator it=myset.iterator();
		
		while(it.hasNext()) {	//hasnext checks that object is exit ot not
			System.out.println(it.next());	//TO GET PARTICLAR LIST
			
		}
	}

}
