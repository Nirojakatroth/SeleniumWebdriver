package JavaDay6;

public class TwoDinemtionalarray {

	public static void main(String[] args) {
		//declare an arrays
				//Approach1 (we know how much values we have to add in a array)
				int b[][]=new int[5][5];
				
				//add/store data
				b[0][0]=100;
				b[1][1]=200;
				b[2][2]=300;
				b[3][3]=400;
				b[4][4]=500;
				
				//Approach2((we dont know how much values we have to add in a array)
				//int z[]={100,200,300,400,500};
				
				//find length of an array
				int a[][]={{100,200},{300,400},{500,600},{700,800},{900,1000}};
				System.out.println(a.length);
				System.out.println(a[0].length);
				
				//read single value from array2nd row and 1st column
				System.out.println(a[2][1]);
				
				//read multiple values from an array(normal for loop)
				for (int i = 0; i < a.length; i++) {         // loop through rows
				    for (int c = 0; c < a[i].length; c++) {  // loop through columns
				        System.out.println(a[i][c]);
				    }

					}
				}

	}
