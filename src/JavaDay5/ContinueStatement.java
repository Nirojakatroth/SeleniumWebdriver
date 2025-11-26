package JavaDay5;

public class ContinueStatement {

	public static void main(String[] args) {
		
		for(int i=1;i<=10;i++)
		{
			if(i==5) {//i want to skip 3,5,9(if(i==3 || i==5 || i==9)
				continue;//result will skip the 5num
				}
				System.out.println(i);
			}

	}

}
