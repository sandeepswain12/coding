package optionalclass;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        String name = null;
        Optional<String> optionalName = Optional.ofNullable(name);

        // Default value if name is null
        System.out.println(optionalName.isPresent());
        //System.out.println(optionalName.get());
        System.out.println(optionalName.orElse("Default Name"));  // Output: Default Name
        System.out.println(optionalName.orElseThrow(()-> new NullPointerException("provide value please")));
    }
}
