package userdefined_Annotations.Beans;

import java.lang.reflect.Field;

public class Test {

	public static void main(String[] args) throws Exception {
	Account acc=new Account("123456789","Rebal star prabhas","savings","60000000");
	acc.getAccountDetails();
	
	System.out.println();
	
	Class cls=Class.forName("userdefined_Annotations.Beans.Account");
	Field f=cls.getDeclaredField("AccholderName");
	User u=f.getAnnotation(User.class);
   System.out.println("Account holder details");
   System.out.println("--------------------------");
   System.out.println("customer id    :"+u.userid());
   System.out.println("customer name   :"+u.username());
   System.out.println("customer Address    :"+u.userAddress());
   System.out.println("customer mobile no   :"+u.umobileno());
   
   System.out.println();
   
   Bank b=(Bank) cls.getAnnotation(Bank.class);
   System.out.println("bank details");
   System.out.println("-------------------");
   System.out.println("Bank id    :"+b.bankid());
   System.out.println("Bank name    :"+b.bankname());
   System.out.println("Bank branch    :"+b.bankbranch());
   System.out.println("Bank contact number   :"+b.contact());

	}

}
