import java.util.*;

public class EndingFilter {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("John", "Karan", "Aman", "Ravi");

        names.stream()
             .filter(name -> name.endsWith("n"))
             .forEach(System.out::println);
    }
}