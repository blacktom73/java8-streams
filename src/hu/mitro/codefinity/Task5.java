package hu.mitro.codefinity;

import java.util.Arrays;
import java.util.List;

public class Task5 {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Use Stream API to find the sum of the squares of even numbers in the list.
        Integer sumOfEvenNumbersSquare = numbers.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .reduce(0, Integer::sum);

        System.out.println(sumOfEvenNumbersSquare);
    }

}
