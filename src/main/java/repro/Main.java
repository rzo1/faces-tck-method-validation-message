package repro;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bean Validation provider: "
                + Validation.buildDefaultValidatorFactory().getValidator().getClass().getName());
        try (SeContainer container = SeContainerInitializer.newInstance().initialize()) {
            HelloService service = container.select(HelloService.class).get();
            try {
                service.sayHello("bar");
                System.out.println("no exception: method validation did not run");
            } catch (ConstraintViolationException e) {
                ConstraintViolation<?> violation = e.getConstraintViolations().iterator().next();
                System.out.println("violation message:       " + violation.getMessage());
                System.out.println("violation constraint:    "
                        + violation.getConstraintDescriptor().getAnnotation().annotationType().getSimpleName());
                System.out.println("exception getMessage():  " + e.getMessage());
                // What MethodValidationIT asserts on the rendered e.getMessage()
                System.out.println("contains \"my message\":    " + e.getMessage().contains("my message"));
                System.out.println("contains \"FooConstraint\": " + e.getMessage().contains("FooConstraint"));
            }
        }
    }
}
