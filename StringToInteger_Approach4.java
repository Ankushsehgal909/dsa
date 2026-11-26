public class StringToInteger_Approach4 {

    // APPROACH 4: StringBuilder Collect-Then-Convert
    // Time: O(n), Space: O(n) for StringBuilder
    // Collects all digits first, then converts - cleaner separation of concerns
    public int myAtoi(String s) {
        int i = 0, n = s.length();

        // Skip leading whitespace
        while (i < n && s.charAt(i) == ' ') i++;
        if (i == n) return 0;

        // Handle sign
        int sign = 1;
        if (s.charAt(i) == '+' || s.charAt(i) == '-') {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // Collect consecutive digits into StringBuilder
        StringBuilder digits = new StringBuilder();
        while (i < n && Character.isDigit(s.charAt(i))) {
            digits.append(s.charAt(i));
            i++;
        }

        // No digits found after optional sign
        if (digits.length() == 0) return 0;

        // Remove leading zeros
        String numStr = digits.toString().replaceFirst("^0+", "");
        if (numStr.isEmpty()) return 0; // All zeros

        // Manual conversion with overflow check using long
        long result = 0;
        for (char c : numStr.toCharArray()) {
            result = result * 10 + (c - '0');
            // Early exit on overflow
            if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        }

        return sign * (int)result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach4 solution = new StringToInteger_Approach4();

        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "0000000000012345678",
                          "-000000000000001", "+-12"};
        int[] expected = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 12345678, -1, 0};

        System.out.println("Approach 4: StringBuilder Collect-Convert");
        for (int i = 0; i < tests.length; i++) {
            int result = solution.myAtoi(tests[i]);
            System.out.printf("Input: %-25s Output: %11d Expected: %11d %s\n",
                "\"" + tests[i] + "\"", result, expected[i], result == expected[i] ? "✓" : "✗");
        }
    }
}