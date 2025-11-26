package JavaDay20;

import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		//HashMap mymap=new HashMap();
		
		HashMap<Integer,String> mymap=new HashMap<Integer,String>();	//integer-key, string-value
		
		//prining keyvalue pairs
		mymap.put(101, "Niru");
		mymap.put(102, "roja");
		mymap.put(103, "nir");
		mymap.put(104, "roja");
		System.out.println(mymap);

		//SIZE of hashmap
		System.out.println(mymap.size());
		
		//remove pair
		mymap.remove(102);
		System.out.println(mymap);
		
		//access specifice key pair
		System.out.println(mymap.get(103));
		
		//get all values of hashmap
		System.out.println(mymap.values());
		
		//get all keys of hashmap
		System.out.println(mymap.keySet());
		
		//get keys along with values of hashmap
		System.out.println(mymap.entrySet());
		
		//reading data from hashmap
		for(Object x:mymap.keySet()) {
			System.out.println(x+" "+mymap.get(x));
			
		}
		
		//remove all elements
		mymap.clear();
		
	}

}
