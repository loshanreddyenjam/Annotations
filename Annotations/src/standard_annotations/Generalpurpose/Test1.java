package standard_annotations.Generalpurpose;

//@Override Annotation

class ipl {

	public void getBatsman() {
		System.out.println("suresh raina");
	}

}

class srh extends ipl {
	@Override
	public void getBatsman() {
		System.out.println("Abhishek sharma");
	}
}

public class Test1 {

	public static void main(String[] args) {
		ipl ipl = new srh();
		ipl.getBatsman();

	}

}
