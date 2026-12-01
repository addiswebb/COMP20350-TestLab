import java.util.Objects;

public class Assertions {
    public static void assertEquals(Object expected, Object actual){
        // Use `Object.equals()` instead of `expected.equals()` so that NullPointerException `null.equals()` cannot happen.
        if (!Objects.equals(actual,expected)){
            throw new AssertionError("Expected "+expected+" got " + actual);
        }
    }

    public static void assertNotEquals(Object expected, Object actual){
        if (Objects.equals(actual,expected)){
            throw new AssertionError("Expected Not "+expected+" got " + actual);
        }
    }


    @FunctionalInterface
    public interface ThrowableRunnable {
        void run() throws Throwable;
    }

    public static void assertThrows(Class<? extends Throwable> expected, ThrowableRunnable r){
        try{
            r.run();
        }catch(Throwable actual){
            if (expected.isInstance(actual)) return;
            else throw new AssertionError("Expected "+expected+" got "+actual);
        }
        throw new AssertionError("Expected "+expected+" but nothing was thrown");
    }

    public static void assertDoesNotThrow(ThrowableRunnable r){
        try{
            r.run();
        }catch(Throwable t){
            throw new AssertionError("Runnable threw "+t);
        }
    }
}
