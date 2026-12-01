package optional;

import java.util.Optional;

import static java.lang.System.out;

public class OptionalSideEffects {

    static Optional<Integer> getNonNullValue(boolean isNonNullValue) {
        return isNonNullValue ? Optional.of(1) : Optional.empty();
    }

    static void main(){
        Optional<Integer> nullValue = getNonNullValue(false);
        Optional<Integer> nonNullValue = getNonNullValue(true);

        // If Present Or Else
        nonNullValue.ifPresentOrElse(out::println,
                () -> out.println("Value not present for nonNullValue")
                );
        /*
        1
         */
        nullValue.ifPresentOrElse(
                out::println,
                () -> out.println("Value not present for nullValue")
                );
        /*
        Value not present for nullValue
         */
        out.println();


        // OR
        out.println(nullValue
                .or(() -> getNonNullValue(false))
                .or(() -> Optional.of(10))
                .orElse(100)
        );
        /*
        10
         */
    }

}
