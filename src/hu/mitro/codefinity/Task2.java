package hu.mitro.codefinity;

import java.util.Arrays;
import java.util.List;

public class Task2 {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eva");

        // Use Stream API to find the length of the longest name in the list.
        names.stream()
                .map(String::length)
                .max(Integer::compareTo)
                .ifPresent(System.out::println);
    }

}
