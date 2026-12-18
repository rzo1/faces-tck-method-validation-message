package repro;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FooConstraintValidator implements ConstraintValidator<FooConstraint, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return "foo".equals(value);
    }
}
