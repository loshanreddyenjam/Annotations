package standard_annotations.MetaAnnotations;

import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Inherited
@Retention(RetentionPolicy.RUNTIME)
@interface ipl {

}

@ipl
class srh {
	public void bestplayer() {
		System.out.println("Abhishek sharma");
	}
}

class rcb extends srh {
	public void proplayer() {
		System.out.println("virat kohli");
	}

}

public class Test1 {

	public static void main(String[] args) {

		System.out.println("srh has @ipl   " + srh.class.isAnnotationPresent(ipl.class));
		System.out.println("rcb has @ipl   " + rcb.class.isAnnotationPresent(ipl.class));

	}

}
