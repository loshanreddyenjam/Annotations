package standard_annotations.Generalpurpose;

@FunctionalInterface
interface I {
	public void m1();

	// public void m2();
}

class A implements I {
	public void m1() {
		System.out.println("m1-method");
	}

}

public class Test4 {

	public static void main(String[] args) {
		I i = new A();
		i.m1();
		

	}

}
