package repro;

import jakarta.enterprise.context.Dependent;

// Same as the TCK's HelloService
@Dependent
public class HelloService {
    public String sayHello(@FooConstraint String mustBeFoo) {
        return "Hello " + mustBeFoo;
    }
}
