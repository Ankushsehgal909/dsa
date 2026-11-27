public class StringToInteger_Approach8 {

    // APPROACH 8: Lookup Table + Single Pass (Branchless-ish)
    // Time: O(n), Space: O(1)
    // Uses precomputed digit values and overflow thresholds for faster parsing
    // Avoids Character.isDigit() call overhead with ASCII range check
    public int myAtoi(String s) {
        int n = s.length();
        int i = 0;

        // Skip whitespace
        while (i < n && s.charAt(i) == ' ') i++;
        if (i == n) return 0;

        // Sign
        int sign = 1;
        char c = s.charAt(i);
        if (c == '+' || c == '-') {
            sign = (c == '-') ? -1 : 1;
            i++;
        }

        // Precomputed overflow thresholds
        final int MAX_DIV_10 = Integer.MAX_VALUE / 10;  // 214748364
        final int MAX_MOD_10 = Integer.MAX_VALUE % 10;  // 7

        int result = 0;

        while (i < n) {
            c = s.charAt(i);
            // ASCII '0'=48 to '9'=57 - faster than Character.isDigit()
            if (c < '0' || c > '9') break;

            int digit = c - '0';

            // Branchless-style overflow check
            if (result > MAX_DIV_10 || (result == MAX_DIV_10 && digit > MAX_MOD_10)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return sign * result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach8 sol = new StringToInteger_Approach8();
        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "+-12", "  00000123"};
        int[] exp = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 0, 123};

        System.out.println("Approach 8: Lookup Table + ASCII Check");
        for (int i = 0; i < tests.length; i++) {
            int r = sol.myAtoi(tests[i]);
            System.out.printf("%-20s %11d %11d %s\n", "\""+tests[i]+"\"", r, exp[i], r==exp[i]?"✓":"✗");
        }
    }
}