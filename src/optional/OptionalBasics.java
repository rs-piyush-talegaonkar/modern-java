package optional;

import java.util.Optional;

import static java.lang.System.out;

public class OptionalBasics {
    static void main(){
        Optional<String> str = Optional.of("Piyush"); // Use when sure that value is not going to be null
        out.println(str.get());

        try {
            Optional.of(null); // Will throw exception
        } catch (Exception e) {
            out.println("Exception while trying to store null inside Optional.of() : " + e);
        }

        Optional<Object> nullableObject = Optional.ofNullable(null); // Will allow null inside
        try {
            out.println(nullableObject.get());
        } catch (Exception e) {
            out.println("Exception while trying to get() the null value in Optional.ofNullable() : " + e);
        }

        Optional<Object> empty = Optional.empty();
        try {
            out.println(empty.get());
        } catch (Exception e) {
            out.println("Exception while trying to get() the empty value in Optional.ofNullable() : " + e);
        }

        /*
        Safe way to extract value from inside optional
         */
        Optional<Double> divide = divide(1.0D, 0.0D);
        out.println(divide.orElse(0.0D));

        Optional<Double> divideCorrect = divide(2.0D, 1.0D);
        long startTimeLong = System.currentTimeMillis();
        out.println(divideCorrect.orElse(pauseAndReturn())); // Caution: other is always evaluated eagerly, even if the Optional is non-empty.
        // The program stops for 5 seconds even if the divideCorrect variable contains non-empty value
        out.println("The program took " + (System.currentTimeMillis() - startTimeLong) + "ms using orElse()\n");

        long startTime = System.currentTimeMillis();
        divideCorrect.ifPresent(out::println);
        out.println("Now printing the same value using ifPresent() in time (milliseconds) : " + (System.currentTimeMillis() - startTime) + "\n");

        // Another way to handle fallback lazily is by using orElseGet()
        long startTimeOrElseGet = System.currentTimeMillis();
        out.println(divideCorrect.orElseGet(OptionalBasics::pauseAndReturn));
        out.println("Now printing the same value using orElseGet() in time (milliseconds) : " + (System.currentTimeMillis() - startTimeOrElseGet) + "\n");

        out.println("Trying out orElseThrow");
        divide.orElseThrow(IllegalArgumentException::new);
    }

    static double pauseAndReturn() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException _) {}

        return 0.0;
    }

    static Optional<Double> divide(double a, double b) {
        if (b == 0.0D) return Optional.empty();

        try {
            return Optional.of(a / b);
        } catch (Exception e) {
            out.println("[divide] Returning empty, exception: " + e);
            return Optional.empty();
        }
    }
}
