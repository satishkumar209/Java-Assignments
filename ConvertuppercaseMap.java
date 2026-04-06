import java.util.*;
import java.util.stream.*;

public class ConvertuppercaseMap {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("java", "python", "mern");

        List<String> result = list.stream()
                                 .map(String::toUpperCase)
                                 .collect(Collectors.toList());

        System.out.println(result); // [JAVA, PYTHON, MERN]
    }
}