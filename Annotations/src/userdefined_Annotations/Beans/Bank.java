package userdefined_Annotations.Beans;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Inherited
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Bank {
	String bankid()default "sbi123";
	String bankname() default "state bank of india";
	String bankbranch()default"Ananthapur";
	String contact()default"999-888-777";

}
