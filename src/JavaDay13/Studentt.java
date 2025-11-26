package JavaDay13;

public class Studentt {
		int age=25;
		String name="abc";
		void m1(int age, String name){
		System.out.println("m1 display");
		System.out.println(this.age);
		}
		public static void main(String args[]){
			Studentt sc=new Studentt();
			sc.m1(30,"abc");
			
		}

	}


