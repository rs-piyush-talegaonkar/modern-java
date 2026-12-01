package functionalProgramming;

public class FunctionalInterfaceBasic {

  static void main() {
    System.out.println(alwaysTrue().test());
    System.out.println(alwaysFalse().test());
  }

  static BooleanFunctionalInterface alwaysTrue() {
    return () -> true;
  }

  static BooleanFunctionalInterface alwaysFalse() {
      return () -> false;
  }

}

@FunctionalInterface
interface BooleanFunctionalInterface {
  boolean test();
}