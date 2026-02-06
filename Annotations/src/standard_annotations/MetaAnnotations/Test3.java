package standard_annotations.MetaAnnotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@interface Role {

}

class spirit {
	// @Role ------->error
	// String mname="spirit";

	@Role
	public void hero() {
		System.out.println("Rebal star prabhas");
	}

	@Role
	public void heroin() {
		System.out.println("Triptii dimri");
	}

	@Role
	public void director() {
		System.out.println("sandeep reddy vanga");
	}

}

public class Test3 {

	public static void main(String[] args) {

		spirit s = new spirit();
		s.hero();
		s.heroin();
		s.director();

	}

}
