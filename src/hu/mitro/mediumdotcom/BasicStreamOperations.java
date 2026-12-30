package hu.mitro.mediumdotcom;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class BasicStreamOperations {

    public static void main(String[] args) {
        // Question 1: Convert list of strings to uppercase
        List<String> words = Arrays.asList("apple", "mango", "banana", "cherry");
        List<String> wordsInUpperCases = words.stream().map(String::toUpperCase).toList();
        System.out.println(wordsInUpperCases);

        // Question 2: Filter even numbers
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        List<Integer> evenNumbers = numbers1.stream().filter(number -> number % 2 == 0).toList();
        System.out.println(evenNumbers);

        // Question 3: Count numbers greater than 10
        List<Integer> numbers2 = Arrays.asList(5, 12, 8, 20, 3, 15, 1);
        long numbersGreaterThan10 = numbers2.stream().filter(number -> number > 10).count();
        System.out.println(numbersGreaterThan10);

        // Question 4: Find names starting with “A”
        List<String> names = Arrays.asList("apple", "mango", "cherry", "banana", "ananan");
        List<String> namesStartingWithA = names.stream().filter(name -> name.startsWith("a")).toList();
        System.out.println(namesStartingWithA);

        // Question 5: Remove null values from a list
        List<String> list = Arrays.asList("apple", "mango", "cherry", "banana", "ananan", null, null);
        List<String> nonNullList = list.stream().filter(Objects::nonNull).toList();
        System.out.println(nonNullList);

        // Question 6: Square all numbers (only even numbers)
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> squareEvenNumbers = numbers.stream().filter(number -> number % 2 == 0).map(number -> number * number).toList();
        System.out.println(squareEvenNumbers);
    }

}
