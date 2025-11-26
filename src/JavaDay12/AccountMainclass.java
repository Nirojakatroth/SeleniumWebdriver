package JavaDay12;

public class AccountMainclass {

	public static void main(String[] args) {
		
		AccountenCapsulation acc=new AccountenCapsulation();
		
		acc.setAccountnum(1234);
		acc.setAccountname("SBI");
		acc.setAmount(12345.99);

		System.out.println(acc.getAccountnum());
		System.out.println(acc.getAccountname());
		System.out.println(acc.getAmount());
	}

}
