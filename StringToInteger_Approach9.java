import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class StringToInteger_Approach9 {

    // APPROACH 9: Java Stream API Functional Style
    // Time: O(n), Space: O(n) for intermediate collections
    // Demonstrates functional programming with streams - more declarative
    // Still does manual conversion, no parseInt/Integer.parseInt used

    public int myAtoi(String s) {
        // Step 1: Trim leading whitespace
        String trimmed = s.stripLeading();
        if (trimmed.isEmpty()) return 0;

        // Step 2: Extract sign
        int sign = 1;
        int startIdx = 0;
        char first = trimmed.charAt(0);
        if (first == '+' || first == '-') {
            sign = (first == '-') ? -1 : 1;
            startIdx = 1;
        }

        // Step 3: Take digits using stream
        String digits = trimmed.substring(startIdx)
            .chars()
            .mapToObj(c -> (char) c)
            .takeWhile(Character::isDigit)
            .map(String::valueOf)
            .collect(Collectors.joining());

        if (digits.isEmpty()) return 0;

        // Step 4: Manual conversion - compute full value, clamp at end
        long result = digits.chars()
            .mapToLong(c -> c - '0')
            .reduce(0L, (acc, digit) -> acc * 10 + digit);

        // Final clamp
        if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;

        return sign * (int) result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach9 sol = new StringToInteger_Approach9();
        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "+-12", "  00000123"};
        int[] exp = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 0, 123};

        System.out.println("Approach 9: Java Stream API Functional");
        for (int i = 0; i < tests.length; i++) {
            int r = sol.myAtoi(tests[i]);
            System.out.printf("%-20s %11d %11d %s\n", "\""+tests[i]+"\"", r, exp[i], r==exp[i]?"✓":"✗");
        }
    }
}