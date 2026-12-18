package repro;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

// Same as ee.jakarta.tck.faces.test.javaee7.cdimethodvalidation.cdimethodvalidation.FooConstraint
@Documented
@Constraint(validatedBy = FooConstraintValidator.class)
@Target({METHOD, FIELD, PARAMETER})
@Retention(RUNTIME)
public @interface FooConstraint {
    String message() default "my message";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
