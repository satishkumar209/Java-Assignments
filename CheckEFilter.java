import java.util.*;

public class CheckEFilter {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "grape", "mango");

        list.stream()
            .filter(s -> s.contains("e"))
            .forEach(System.out::println);
    }
}