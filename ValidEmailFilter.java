import java.util.*;

public class ValidEmailFilter {
    public static void main(String[] args) {
        List<String> emails = Arrays.asList(
            "abc@gmail.com",
            "test@domain",
            "user@yahoo.com",
            "invalidemail"
        );

        emails.stream()
              .filter(e -> e.contains("@") && e.contains("."))
              .forEach(System.out::println);
    }
}