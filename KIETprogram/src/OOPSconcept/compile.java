package OOPSconcept;

class bank{
	void deposit(int amt) {
		System.out.println("Deposit through cash");
	}
	void deposit(int amt, String cheque) {
		System.out.println("Deposit through cheque");
	}
	void deposit(int amt, String upIid, String name) {
		System.out.println("Deposit through upi");
	}
}

public class compile {
	public static void main(String[] args) {
		bank b=new bank();
		b.deposit(500);
		b.deposit(500,"23rh");
		b.deposit(500, "9*&^", "Rahul");
	}
}

