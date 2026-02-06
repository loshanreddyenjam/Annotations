package standard_annotations.MetaAnnotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@interface player{
	
}
@player
class sunrisers{
	
	public void batsman() {
		System.out.println("Abhishek sharma");
	}
	
	public void bowler() {
		System.out.println("pat cummins");
	}
}


public class Test4 {

	public static void main(String[] args) {
	
		sunrisers srh=new sunrisers();
		srh.batsman();
		srh.bowler();
		
		System.out.println();
		
		System.out.println("sunrisers has   @player    : "+sunrisers.class.isAnnotationPresent(player.class));

	}

}
