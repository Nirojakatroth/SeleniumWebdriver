package JavaDay4;

public class SwitchcaseProgram {

	public static void main(String[] args) {
		int weeknum=6;
		switch(weeknum) {
		case 1:System.out.println("Sunday");break;//jumpout from that block
		case 2:System.out.println("Monday");break;
		case 3:System.out.println("Tuesday");break;
		case 4:System.out.println("Wednesday");break;
		case 5:System.out.println("Thursday");break;
		case 6:System.out.println("Friday");break;
		case 7:System.out.println("Saturday");break;
		default:System.out.println("Envalid week number");
		}
	}
}
