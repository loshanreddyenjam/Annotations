package userdefined_Annotations.Beans;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Inherited
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface User {
	
	String userid()default"2323";
	String username()default"prabhas";
	String userAddress()default"hyderabad";
	String umobileno()default "1111111111";
	

}
