import java.util.*;
import java.util.stream.*;

public class lengthStringMap {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("javaScript", "Stream");

        List<Integer> result = list.stream()
                                  .map(String::length)
                                  .collect(Collectors.toList());

        System.out.println(result); // [4, 6]
    }
}