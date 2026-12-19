package hu.mitro.codefinity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Task3 {

    public static void main(String[] args) {
        List<String> sentences = Arrays.asList(
                "Java Stream API provides a fluent interface for processing sequences of elements.",
                "It supports functional-style operations on streams of elements, such as map-reduce transformations.",
                "In this exercise, you need to count the total number of words in all sentences."
        );

        // Use Stream API to count the total number of distinct words (case-insensitive) in all the sentences.
        long distinctWordCount = sentences.stream()
                .flatMap(line -> Stream.of(line.split(" ")))
                .distinct()
                .count();

        System.out.println(distinctWordCount);
    }

}
