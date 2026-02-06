package standard_annotations.Generalpurpose;

//@Deprecated--this thing can be work but it should be avoided.

class calculator {
	@Deprecated
	public int add(int x, int y) {
		return x + y;

	}

	public int sum(int x, int y) {
		return x + y;
	}
}

public class Test2 {

	public static void main(String[] args) {
		
		calculator cal=new calculator();
		int res1=cal.add(10,20);
		int res2=cal.sum(10, 20);
		System.out.println(res1);
		System.out.println(res2);

	}

}
