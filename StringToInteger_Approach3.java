public class StringToInteger_Approach3 {

    // APPROACH 3: Character Array with Early Exit & Leading Zero Skip
    // Time: O(n), Space: O(1) (excluding input char array)
    // Optimizes by skipping leading zeros early and using char array for faster access
    public int myAtoi(String s) {
        if (s == null || s.isEmpty()) return 0;

        char[] chars = s.toCharArray();
        int n = chars.length;
        int idx = 0;

        // Skip leading whitespace
        while (idx < n && chars[idx] == ' ') idx++;
        if (idx == n) return 0;

        // Handle sign
        int sign = 1;
        if (chars[idx] == '+' || chars[idx] == '-') {
            sign = (chars[idx] == '-') ? -1 : 1;
            idx++;
        }

        // Skip leading zeros (optimization - reduces iterations)
        while (idx < n && chars[idx] == '0') idx++;

        // Parse digits
        int result = 0;
        int digitsParsed = 0;

        while (idx < n && Character.isDigit(chars[idx])) {
            int digit = chars[idx] - '0';
            digitsParsed++;

            // Overflow check: result * 10 + digit > MAX_VALUE
            if (result > Integer.MAX_VALUE / 10 ||
                (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            idx++;
        }

        // If no actual digits were parsed (only zeros or nothing), return 0
        if (digitsParsed == 0) return 0;

        return sign * result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach3 solution = new StringToInteger_Approach3();

        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "0000000000012345678",
                          "-000000000000001"};
        int[] expected = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 12345678, -1};

        System.out.println("Approach 3: Char Array with Zero Skip");
        for (int i = 0; i < tests.length; i++) {
            int result = solution.myAtoi(tests[i]);
            System.out.printf("Input: %-25s Output: %11d Expected: %11d %s\n",
                "\"" + tests[i] + "\"", result, expected[i], result == expected[i] ? "✓" : "✗");
        }
    }
}