package hu.mitro.mediumdotcom;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsTasks {

    public static void main(String[] args) {

        // Question 7: Convert stream to list
        List<String> words = Arrays.asList("Java", "Stream", "API");
//        List<String> list1 = words.stream().toList();
        List<String> list1 = words.stream().collect(Collectors.toList());
        System.out.println(list1);

        // Question 8: Join strings with comma delimiter
        List<String> names1 = Arrays.asList("Alice", "Bob", "Charlie");
        String joinedNames = names1.stream().collect(Collectors.joining(","));
        System.out.println(joinedNames);

        // Question 9: Count elements using collector
        List<String> list2 = Arrays.asList("apple", "mango", "cherry", null);
//        long count = list2.stream().filter(Objects::nonNull).count();
        long count = list2.stream().filter(Objects::nonNull).collect(Collectors.counting());
        System.out.println(count);

        // Question 10: Convert to Set
        List<String> names2 = Arrays.asList("A", "B", "C", "A", "B");
        Set<String> set = names2.stream().collect(Collectors.toSet());
        System.out.println(set);

    }

}
