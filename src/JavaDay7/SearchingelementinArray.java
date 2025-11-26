package JavaDay7;

public class SearchingelementinArray {

	public static void main(String[] args) {
		//search element in array(linear search)
		int a[]= {10,20,30,40,50};
		int search_element=60;
		
		for(int i=0;i<=a.length-1;i++) {
			if(a[i]==search_element) {
				System.out.println("Element found");
				break;
			}
			}
		
			System.out.println("element not found");
		

	}

}
