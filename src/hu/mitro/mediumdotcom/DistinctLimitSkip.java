package hu.mitro.mediumdotcom;

import java.util.Arrays;
import java.util.List;

public class DistinctLimitSkip {

    public static void main(String[] args) {
        // Question 18: Remove duplicates
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3);
        List<Integer> distinctNumbers = numbers.stream()
                .distinct()
                .toList();
        System.out.println(distinctNumbers);

        // Question 19: Get first 3 elements
        List<Integer> first3Elements = numbers.stream()
                .limit(3)
                .toList();
        System.out.println(first3Elements);

        // Question 20: Skip first 2 elements
        List<Integer> numbersFrom3rd = numbers.stream()
                .skip(2)
                .toList();
        System.out.println(numbersFrom3rd);



    }

}
