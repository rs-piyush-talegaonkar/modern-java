package functionalProgramming;

import java.util.logging.Logger;

public class FunctionalInterfaceAdvanced {

    private static final Logger LOG = Logger.getLogger(FunctionalInterfaceAdvanced.class.getName());

    static void main(){
        String a = "Piyush";
        String b = "Talegaonkar";
        String concat = concatOperation.operate(a, b);
        String longerStringValue = longerString.operate(a, b);

        LOG.info(concat);
        LOG.info(longerStringValue);
    }

    static DuoOperation concatOperation = (a, b) -> {
        char charA = a.charAt(0);
        char charB = b.charAt(0);
        return String.valueOf(charA).concat(String.valueOf(charB));
    };

    static DuoOperation longerString = (a, b) -> a.length() > b.length() ? a : b;

}

@FunctionalInterface
interface DuoOperation {
    String operate(String a, String b);
}
