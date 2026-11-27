public class StringToInteger_Approach6 {

    // APPROACH 6: Recursive Descent Parser Style
    // Time: O(n), Space: O(n) call stack
    // Demonstrates parser combinator pattern - each method handles one grammar rule
    private String s;
    private int idx = 0;
    private int n;

    public int myAtoi(String s) {
        this.s = s;
        this.idx = 0;
        this.n = s.length();

        skipWhitespace();
        int sign = parseSign();
        long result = parseNumber();

        result *= sign;

        if (result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (result < Integer.MIN_VALUE) return Integer.MIN_VALUE;

        return (int) result;
    }

    private void skipWhitespace() {
        while (idx < n && s.charAt(idx) == ' ') idx++;
    }

    private int parseSign() {
        if (idx < n) {
            if (s.charAt(idx) == '-') { idx++; return -1; }
            if (s.charAt(idx) == '+') { idx++; return 1; }
        }
        return 1;
    }

    private long parseNumber() {
        long result = 0;
        boolean hasDigits = false;

        while (idx < n && Character.isDigit(s.charAt(idx))) {
            hasDigits = true;
            result = result * 10 + (s.charAt(idx) - '0');
            // Early overflow detection
            if (result > Integer.MAX_VALUE) return Integer.MAX_VALUE + 1L;
            idx++;
        }

        return hasDigits ? result : 0;
    }

    public static void main(String[] args) {
        StringToInteger_Approach6 sol = new StringToInteger_Approach6();
        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "+-12"};
        int[] exp = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 0};

        System.out.println("Approach 6: Recursive Descent Parser");
        for (int i = 0; i < tests.length; i++) {
            int r = sol.myAtoi(tests[i]);
            System.out.printf("%-20s %11d %11d %s\n", "\""+tests[i]+"\"", r, exp[i], r==exp[i]?"✓":"✗");
        }
    }
}