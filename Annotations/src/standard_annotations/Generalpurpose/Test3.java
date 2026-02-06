package standard_annotations.Generalpurpose;

import java.util.ArrayList;
import java.util.List;

class Sunrisers {
	@SuppressWarnings("unchecked")
	public void playersnames() {

		List l = new ArrayList();
		l.add("Abhishek sharma");
		l.add("ishan kishan");
		l.add("head");
		l.add("nitish reddy");
		l.add("klassean");

		System.out.println(l);

	}
}

public class Test3 {

	public static void main(String[] args) {
		Sunrisers srh = new Sunrisers();
		
		srh.playersnames();

	}

}
