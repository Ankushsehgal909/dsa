public class StringToInteger_Approach1 {

    // APPROACH 1: Standard Iterative with Manual Overflow Check
    // Time: O(n), Space: O(1)
    // Classic single-pass with explicit overflow checking before each operation
    public int myAtoi(String s) {
        int i = 0, n = s.length();

        // Step 1: Skip leading whitespace
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Check sign
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // Step 3: Convert digits with overflow check
        int result = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            // Check overflow before multiplying by 10 and adding digit
            // MAX_VALUE = 2147483647, so MAX_VALUE/10 = 214748364
            // If result > 214748364, overflow on *10
            // If result == 214748364 and digit > 7, overflow on +digit
            if (result > Integer.MAX_VALUE / 10 ||
                (result == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return sign * result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach1 solution = new StringToInteger_Approach1();

        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123"};
        int[] expected = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0};

        System.out.println("Approach 1: Standard Iterative");
        for (int i = 0; i < tests.length; i++) {
            int result = solution.myAtoi(tests[i]);
            System.out.printf("Input: %-20s Output: %11d Expected: %11d %s\n",
                "\"" + tests[i] + "\"", result, expected[i], result == expected[i] ? "✓" : "✗");
        }
    }
}