package functionalProgramming;

import java.util.List;

import static java.lang.System.out;

public class StreamsBasic {

    static void main(){
        List<String> names = List.of("rohan", "priya", "amit");
        names.stream()
                .map(String::toUpperCase)
                .forEach(out::println);
        out.println();


        List<List<String>> departments = List.of(
                List.of("Rohan", "Priya", "Piyush"),
                List.of("Amit", "Neha")
        );
        departments.stream()
                .mapToInt(List::size) // IntStream
                .forEach(out::println);
        out.println();

        departments.stream() // Stream<List<>>
                .flatMap(List::stream) // Stream<String>
                .forEach(out::println);
    }

}
