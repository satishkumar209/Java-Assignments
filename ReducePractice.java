import java.util.*;

public class ReducePractice {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<String> words = Arrays.asList("java", "stream", "programming", "code");

        // 1. Sum of all elements
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("1. Sum = " + sum);

        // 2. Multiply all numbers
        int product = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("2. Product = " + product);

        // 3. Maximum value
        int max = numbers.stream()
                .reduce(Integer.MIN_VALUE, Integer::max);
        System.out.println("3. Max = " + max);

        // 4. Minimum value
        int min = numbers.stream()
                .reduce(Integer.MAX_VALUE, Integer::min);
        System.out.println("4. Min = " + min);

        // 5. Concatenate strings
        String concat = words.stream()
                .reduce("", (a, b) -> a + b);
        System.out.println("5. Concatenated = " + concat);

        // 6. Count even numbers
        int evenCount = numbers.stream()
                .reduce(0, (count, n) -> n % 2 == 0 ? count + 1 : count);
        System.out.println("6. Even Count = " + evenCount);

        // 7. Sum of even numbers
        int sumEven = numbers.stream()
                .reduce(0, (s, n) -> n % 2 == 0 ? s + n : s);
        System.out.println("7. Sum of Even = " + sumEven);

        // 8. Longest string
        String longest = words.stream()
                .reduce("", (a, b) -> a.length() > b.length() ? a : b);
        System.out.println("8. Longest String = " + longest);

        // 9. String with highest number of vowels
        String maxVowelString = words.stream()
                .reduce("", (a, b) -> countVowels(a) > countVowels(b) ? a : b);
        System.out.println("9. Max Vowel String = " + maxVowelString);

        // 10. Reverse a string
        String str = "hello";
        String reversed = Arrays.stream(str.split(""))
                .reduce("", (a, b) -> b + a);
        System.out.println("10. Reversed String = " + reversed);
    }

    // Helper method for counting vowels
    public static int countVowels(String s) {
        return (int) s.chars()
                .filter(c -> "aeiouAEIOU".indexOf(c) != -1)
                .count();
    }
}