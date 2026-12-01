package optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.lang.System.out;

class User {
    Long id;
    Optional<String> name; // Using Optional as a field is an antipattern

    public User() {}

    public User(long id, Optional<String> name) {
        this.id = id;
        this.name = name;
    }

    static Optional<User> sampleOptional() {
        User user = new User();
        user.id = 1L;
        user.name = Optional.of("Piyush");
        return Optional.of(user);
    }

    static List<User> sampleList() {
        List<User> users = new ArrayList<>();

        users.add(new User(1L, Optional.of("Piyush")));
        users.add(new User(2L, Optional.empty()));

        return users;
    }
}

/**
 * Optional.stream() converts an Optional<T> into a Stream<T> of either 0 or 1 element. This eliminates clunky .filter(Optional::isPresent).map(Optional::get) pipelines when processing collections of optionals.
 */
public class OptionalStream {

    static void main(){
        Optional<User> user = User.sampleOptional();

        // Map vs Flatmap
        Optional<Optional<String>> nameMap = user.map(u -> u.name);
        Optional<String> nameFlatmap = user.flatMap(u -> u.name);
        out.println("Map: " + nameMap.get());
        out.println("Flatmap: " + nameFlatmap.get() + "\n");


        // Stream
        List<User> users = User.sampleList();

        // Print all names irrespective of empty
        users.stream()
                .map(u -> u.name) // Stream<Optional<>>
                .forEach(out::println);
        out.println();
        /*
        Optional[Piyush]
        Optional.empty
         */

        // Print only non-empty
        users.stream()
                .map(u -> u.name)
                .flatMap(Optional::stream)
                .forEach(out::println);
        /*
        Piyush
         */
    }

}
