# TestLab

## Test.java
Create a public interface Test annotation
It should be restricted to Methods only and retained during Runtime so that it can be seen by Reflection API.

## TestRunner.java
Create a public class TestRunner
It should have an testInstance field which can store any instantiated object.
It should have a testMethods field. This will store the @Test annotated methods found from the Reflection API.

### Constructor
TestRunner's constructor should take a any kind of Class.
Use the class to fill testInstance and testMethods appropriately.

### runTests
Should state the class that is being run.
Should run every test method, and report the outcome.
Should report the result, how many passed/total.

## Assertions.java

Create a public class Assertions.
Implement at least a static assertEquals function. Which can compare any two objects to see if they are equal.
Make sure it works on invalid input too.

# Finally
Use the TestRunner
Either take an existing lab/project or implement your own class with @Test methods to be tested.
You can add extra `Assertions` where neeeded

# Extra
* Allow user to ignore passed tests by not printing them.
* Allow user to show/hide errors raised by each test.
* Create a MultiTestRunner which can run tests for many Classes together.

# Tips
* Use `Object.equals` for comparing Objects
  * `a.equals(b)` -> `null.equals(b)` (`NullPointerException`)
  * `a==b` -> `("Hello"=="Hello") = False` (Fails on references to equal objects, like Strings)
  * `Object.equals(a,b)` -> `Object.equals(null,null)` (Works in every situation)
* Use `e.getCause()` for printing Test errors
  * Invoking a method from Reflection API wraps any thrown exceptions with `InvokationTargetException`
  * Printing `e` directly will not be helpful.
  * `e.getCause()` will print the actual exception raised by your test functions

