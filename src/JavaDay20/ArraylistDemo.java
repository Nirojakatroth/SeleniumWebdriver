package JavaDay20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import JavaDay10.Employee;

public class ArraylistDemo {

	public static void main(String[] args) {
		
		//Declaration hetrogenious data
		
		ArrayList mylist=new ArrayList();//it will allow the all types of objects or datatypes
		//List mylist=new ArrayList();
		
		//homogenious data
		//ArrayList <Integer>mylist=new ArrayList<Integer>(); //allow only which type of data
		//ArrayList <Employee>mylist=new ArrayList<Employee>();//emp class it will store multiple emp objects.
		
		//adding data into arraylist
		mylist.add(100);
		mylist.add(10.2);
		mylist.add("Niru");
		mylist.add('A');
		mylist.add(100);
		mylist.add(true);
		mylist.add(null);
		mylist.add(null);
		
		//size of array
		System.out.println(mylist.size());
		
		//print data from arraylist
		System.out.println(mylist);
		
		//remove object from arraylist
		mylist.remove(3);
		System.out.println(mylist);
		
		//insert object in arraylist
		mylist.add(4, 300);
		System.out.println(mylist);
		
		//modify element in arraylist
		mylist.set(1, "hii");
		System.out.println(mylist);
		
		//access specific element from arraylist
		//mylist.get(5);
		System.out.println(mylist.get(5));
		
		//reading all elements from arraylist using normal forloop
		/*for(int i=0;i<=mylist.size()-1;i++){
			System.out.println(mylist.get(i));
		}*/
		
		//enhanced/each for loop
		/*for(Object x:mylist) {	//to extract variables we use x
			System.out.println(x);
		}*/
		
		//using iterator(we dont the how many objects are present at this time use
		
		Iterator it=mylist.iterator();
		
		while(it.hasNext()) {	//hasnext checks that object is exit ot not
			System.out.println(it.next());	//TO GET PARTICLAR LIST
			
		}
		
		//remove all elements in arraylist
		mylist.clear();
		System.out.println(mylist);
		
		
		}
		
	}

