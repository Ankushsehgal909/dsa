public class StringToInteger_Approach5 {

    // APPROACH 5: Single Pass with Flags (Most Compact)
    // Time: O(n), Space: O(1)
    // Uses boolean flags to track parsing state in a single loop
    // Most compact implementation - good for interviews
    public int myAtoi(String s) {
        int i = 0, n = s.length();
        int sign = 1;
        int result = 0;
        boolean signSeen = false;
        boolean digitSeen = false;

        while (i < n) {
            char c = s.charAt(i);

            if (c == ' ') {
                // Whitespace only allowed before sign/digits
                if (signSeen || digitSeen) break;
            } else if (c == '+' || c == '-') {
                // Sign only allowed once, before any digits
                if (signSeen || digitSeen) break;
                sign = (c == '-') ? -1 : 1;
                signSeen = true;
            } else if (Character.isDigit(c)) {
                int digit = c - '0';
                digitSeen = true;

                // Overflow check using integer arithmetic
                // MAX_VALUE = 2147483647, MAX_VALUE/10 = 214748364
                if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                    return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }

                result = result * 10 + digit;
            } else {
                // Any other character terminates parsing
                break;
            }

            i++;
        }

        return sign * result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach5 solution = new StringToInteger_Approach5();

        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "0000000000012345678",
                          "-000000000000001", "+-12", "  0000000000012345678"};
        int[] expected = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 12345678, -1, 0, 12345678};

        System.out.println("Approach 5: Single Pass with Flags");
        for (int i = 0; i < tests.length; i++) {
            int result = solution.myAtoi(tests[i]);
            System.out.printf("Input: %-25s Output: %11d Expected: %11d %s\n",
                "\"" + tests[i] + "\"", result, expected[i], result == expected[i] ? "✓" : "✗");
        }
    }
}