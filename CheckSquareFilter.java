import java.util.*;

public class CheckSquareFilter {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 15, 20, 25);

        list.stream()
            .filter(n -> n * n > 500)
            .forEach(System.out::println);
    }
}