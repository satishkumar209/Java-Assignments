import java.util.*;
import java.util.stream.*;

public class MultinumberMap {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4);

        List<Integer> result = list.stream()
                                  .map(n -> n * 2)
                                  .collect(Collectors.toList());

        System.out.println(result); // [2, 4, 6, 8]
    }
}