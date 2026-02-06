package userdefined_Annotations.Beans;

@Bank
public class Account {
	String Accno;
	@User
	String AccholderName;
	String AccountType;
	String Accbal;

	public Account(String accno, String accholderName, String accountType, String accbal) {

		Accno = accno;
		AccholderName = accholderName;
		AccountType = accountType;
		Accbal = accbal;
	}

	public void getAccountDetails() {
		System.out.println("Account details");
		System.out.println("-----------------------------");
		System.out.println("Account number  :" + Accno);
		System.out.println("Account holder name :" + AccholderName);
		System.out.println("Account Type  :" + AccountType);
		System.out.println("Account balance :" + Accbal);
	}

}
