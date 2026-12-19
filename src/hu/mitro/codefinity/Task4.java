package hu.mitro.codefinity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task4 {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");

        // Use Stream API to find the concatenation of the first two words that have even lengths.
        String firstTwoEvenLengthWords = words.stream()
                .filter(word -> word.length() % 2 == 0)
                .limit(2)
                .collect(Collectors.joining());

        System.out.println(firstTwoEvenLengthWords);
    }

}
