package JavaDay3;

public class IncrementDecrement {
	public static void main(String[] args) {
		//increment operator ++
		
		//case1 
		int a=15;
		a++;	//a=a+1; 
		System.out.println(a);
		
		//case2 Post increment
		int b =15;
		int res=b++;
		System.out.println(res);//first assignment happen later increment happen
		System.out.println(b);
		
		//case3 pre increment
		int c =15;
		int result=++c;//first increment happen later assignment happen
		System.out.println(result);
		
		//Decrement operator --
		int d=15;
		d--;	//a=a+1; 
		System.out.println(d);
		
		//case2 Post decrement
		int e =15;
		int ans=e--;
		System.out.println(ans);
		System.out.println(e);
		
		//case3 pre Decrement
		int f =15;
		int ans2=--f;//first decrement happen later assignment happen
		System.out.println(ans2);
		
	}

}
