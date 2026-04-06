import java.util.*;
import java.util.stream.*;

public class StreamTasks {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 23, 44, 55, 66, 78, 90, 12, 34, 66, 78);

        // 1. Print only the first 5 even numbers from the list
        System.out.println("First 5 even numbers:");
        list.stream()
            .filter(n -> n % 2 == 0)
            .limit(5)
            .forEach(System.out::println);

        // 2. Skip last 2 elements using stream
        System.out.println("\nAfter skipping last 2 elements:");
        list.stream()
            .limit(list.size() - 2)
            .forEach(System.out::println);

        // 3. Count how many numbers are greater than 50
        long countGreater50 = list.stream()
                                 .filter(n -> n > 50)
                                 .count();
        System.out.println("\nCount of numbers > 50: " + countGreater50);

        // 4. Count distinct elements from the list
        long distinctCount = list.stream()
                                 .distinct()
                                 .count();
        System.out.println("Distinct element count: " + distinctCount);

        // 5. Skip first 2 numbers, then take next 3 and print
        System.out.println("\nSkip first 2, take next 3:");
        list.stream()
            .skip(2)
            .limit(3)
            .forEach(System.out::println);

        // 6. Count distinct values after skipping first 3
        long distinctAfterSkip = list.stream()
                                     .skip(3)
                                     .distinct()
                                     .count();
        System.out.println("\nDistinct count after skipping first 3: " + distinctAfterSkip);
    }
}