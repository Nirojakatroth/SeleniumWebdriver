package JavaDay6;

public class Singledementionalarray {

	public static void main(String[] args) {
		//declare an arrays
		//Approach1 (we know how much values we have to add in a array)
		int b[]=new int[5];
		
		//add/store data
		b[0]=100;
		b[1]=200;
		b[2]=300;
		b[3]=400;
		b[4]=500;
		
		//Approach2((we dont know how much values we have to add in a array)
		//int z[]={100,200,300,400,500};
		
		//find length of an array
		int a[]={100,200,300,400,500};
		System.out.println(a.length);
		
		//read single value from array
		//System.out.println(a[4]);
		
		//read multiple values from an array(normal for loop)
		for(int x=0;x<=a.length-1;x++) {
			System.out.println(a[x]);
			
		//read multiple values from an array enhanced/eachforloop)
			for(int y:b) {
				System.out.println(y);
			}
		}
	}

}
