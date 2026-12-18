# Method validation: the ConstraintViolationException message is provider specific

Reproducer for a challenge of `MethodValidationIT#testCorrectUsage2` and
`#testIncorrectUsage` (Jakarta Faces 4.1 TCK).

`FooConstraint` and `HelloService` are copied from the TCK app
(`tck/faces22/cdiMethodValidation`). `Main` calls `sayHello("bar")` through
CDI, so the Bean Validation integration validates the parameter, then prints
what the TCK's `UserBean` renders: `ConstraintViolationException.getMessage()`.

Each provider runs on the CDI container it integrates with:

| Profile | CDI | Bean Validation |
|---|---|---|
| `bval` | Apache OpenWebBeans SE 4.1.1 | Apache BVal 3.1.0 |
| `hv` | Weld SE 6.0.3.Final | Hibernate Validator 9.0.1.Final |

```sh
mvn -q -Pbval compile exec:java
mvn -q -Phv compile exec:java
```

Output (Java 21):

```
===== -Pbval
Bean Validation provider: org.apache.bval.jsr.ValidatorImpl
violation message:       my message
violation constraint:    FooConstraint
exception getMessage():  sayHello.arg0: my message
contains "my message":    true
contains "FooConstraint": false

===== -Phv
Bean Validation provider: org.hibernate.validator.internal.engine.ValidatorImpl
violation message:       my message
violation constraint:    FooConstraint
exception getMessage():  1 constraint violation(s) occurred during method validation.
Constructor or Method: public java.lang.String repro.HelloService.sayHello(java.lang.String)
Argument values: [bar]
Constraint violations:
 (1) Kind: PARAMETER
 parameter index: 0
 message: my message
 root bean: repro.HelloService$Proxy$_$$_WeldSubclass@645fb00d
 property path: sayHello.arg0
 constraint: @repro.FooConstraint(message="my message", payload={}, groups={})
contains "my message":    true
contains "FooConstraint": true
```

Both providers validate the method and throw a `ConstraintViolationException`
with the same violation (message `my message`, constraint `FooConstraint`).
Only the exception message text differs: BVal uses the
`ConstraintViolationException(Set)` constructor of the validation API, which
builds the message from the property path and the violation message;
Hibernate Validator builds its own message, which includes the constraint
annotation.
