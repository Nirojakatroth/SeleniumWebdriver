package JavaDay9;

public class ReverseaString {

	public static void main(String[] args) {
		
		//approach1 length(),char()
		String s="Niroja";
		String reverse="";
		
		for(int i=s.length()-1;i>=0;i--){
			
			reverse=reverse+s.charAt(i);
		}
		System.out.println(reverse);
		
		
			
			
		}
	}
