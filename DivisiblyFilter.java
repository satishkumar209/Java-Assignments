import java.util.*;

public class DivisiblyFilter {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 5, 9, 10, 15, 18, 20);

        list.stream()
            .filter(n -> n % 3 == 0 && n % 5 != 0)
            .forEach(System.out::println);
    }
}