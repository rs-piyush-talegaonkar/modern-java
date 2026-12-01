package functionalProgramming;

import java.util.Objects;

public class FunctionComposition {

    static CompositionOperation increment = a -> a + 1;
    static CompositionOperation square = a -> a * a;

    static CompositionOperation incrementThenSquare = increment.andThen(square);
    static CompositionOperation squareThenIncrement = square.andThen(increment);
    static CompositionOperation incrementThenSquareThenIncrement = incrementThenSquare.andThen(increment);

    static void main(){
        int a = 2;
        System.out.println(incrementThenSquare.operate(a)); // (2 + 1)** => 9
        System.out.println(squareThenIncrement.operate(a)); // (2**) + 1 ==> 5
        System.out.println(incrementThenSquareThenIncrement.operate(a)); // ((2 + 1)** + 1) => 10
    }
}

@FunctionalInterface
interface CompositionOperation {
    int operate(int a);

    default CompositionOperation andThen(CompositionOperation after) {
        Objects.requireNonNull(after);
        return (int a) -> after.operate(operate(a));
    }
}
