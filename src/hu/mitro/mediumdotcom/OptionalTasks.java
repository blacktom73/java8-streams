package hu.mitro.mediumdotcom;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalTasks {

    public static void main(String[] args) {
        // Question 21: Find first element
        // Question 22: Handle null safely
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3);
        Optional<Integer> firstNumber = numbers.stream().findFirst();
        firstNumber.ifPresent(System.out::println);

        // Question 23: Default value if not present
//        String result = Optional.ofNullable(getValue()).orElse("Default Value"); // Example of medium.com

    }

}
