package hu.mitro.codefinity;

import java.util.Arrays;
import java.util.List;

public class Task1 {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Use Stream API to square each number in the list and collect the result into a new list.
        List<Integer> result = numbers.stream()
                .map(number -> number * number)
                .toList();

        System.out.println(result);
    }

}