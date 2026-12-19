package hu.mitro.geeksforgeeks;

import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class Task1 {

    public static void main(String[] args) {
        int[] input = new int[] {1, 2, 3, 4};
        System.out.println(streamAverage(input));
        System.out.println(streamMin(input));
        System.out.println(streamMax(input));
        System.out.println(streamSum(input));
        System.out.println(streamFilter(input));
    }

    public static double streamAverage(int[] arr) {
        OptionalDouble average = Arrays.stream(arr).average();
        return average.isPresent() ? average.getAsDouble() : 0;
    }

    public static int streamMin(int[] arr) {
        OptionalInt min = Arrays.stream(arr).min();
        return min.isPresent() ? min.getAsInt() : 0;
    }

    public static int streamMax(int[] arr) {
        OptionalInt max = Arrays.stream(arr).max();
        return max.isPresent() ? max.getAsInt() : 0;
    }

    public static int streamSum(int[] arr) {
        OptionalInt sum = Arrays.stream(arr).reduce(Integer::sum);
        return sum.isPresent() ? sum.getAsInt() : 0;
    }

    public static int streamFilter(int[] arr) {
        OptionalInt maxOdd = Arrays.stream(arr).filter(number -> number % 2 == 1).max();
        return maxOdd.isPresent() ? maxOdd.getAsInt() : -1;
    }

}
