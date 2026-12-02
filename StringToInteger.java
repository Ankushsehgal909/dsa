public class StringToInteger {

    // ============================================================
    // APPROACH 1: Standard Iterative with Manual Overflow Check
    // ============================================================
    public static class Solution1 {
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

            // Step 3: Convert digits
            int result = 0;
            while (i < n && Character.isDigit(s.charAt(i))) {
                int digit = s.charAt(i) - '0';

                // Check overflow before multiplying
                if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                    return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }

                result = result * 10 + digit;
                i++;
            }

            return sign * result;
        }
    }

    // ============================================================
    // APPROACH 2: State Machine (Finite State Automaton)
    // ============================================================
    public static class Solution2 {
        enum State { START, SIGN, NUMBER, END }

        public int myAtoi(String s) {
            State state = State.START;
            int sign = 1;
            long result = 0; // Use long to detect overflow easily

            for (char c : s.toCharArray()) {
                switch (state) {
                    case START:
                        if (c == ' ') {
                            // Stay in START
                        } else if (c == '+' || c == '-') {
                            sign = (c == '-') ? -1 : 1;
                            state = State.SIGN;
                        } else if (Character.isDigit(c)) {
                            result = c - '0';
                            state = State.NUMBER;
                        } else {
                            state = State.END;
                        }
                        break;

                    case SIGN:
                        if (Character.isDigit(c)) {
                            result = c - '0';
                            state = State.NUMBER;
                        } else {
                            state = State.END;
                        }
                        break;

                    case NUMBER:
                        if (Character.isDigit(c)) {
                            result = result * 10 + (c - '0');
                            // Check overflow using long
                            if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
                            if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
                        } else {
                            state = State.END;
                        }
                        break;

                    case END:
                        // Do nothing, already finished
                        break;
                }

                if (state == State.END) break;
            }

            return sign * (int)result;
        }
    }

    // ============================================================
    // APPROACH 3: Character Array with Early Exit & Validation
    // ============================================================
    public static class Solution3 {
        public int myAtoi(String s) {
            if (s == null || s.isEmpty()) return 0;

            char[] chars = s.toCharArray();
            int n = chars.length;
            int idx = 0;

            // Skip whitespace
            while (idx < n && chars[idx] == ' ') idx++;
            if (idx == n) return 0;

            // Check sign
            int sign = 1;
            if (chars[idx] == '+' || chars[idx] == '-') {
                sign = (chars[idx] == '-') ? -1 : 1;
                idx++;
            }

            // Skip leading zeros
            while (idx < n && chars[idx] == '0') idx++;

            // Parse digits
            int result = 0;
            int digitsParsed = 0;

            while (idx < n && Character.isDigit(chars[idx])) {
                int digit = chars[idx] - '0';
                digitsParsed++;

                // Check overflow: result * 10 + digit > MAX_VALUE
                if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                    return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }

                result = result * 10 + digit;
                idx++;
            }

            // If no digits were parsed (after sign/zeros), return 0
            if (digitsParsed == 0) return 0;

            return sign * result;
        }
    }

    // ============================================================
    // APPROACH 4: StringBuilder-based Parsing (Collect then Convert)
    // ============================================================
    public static class Solution4 {
        public int myAtoi(String s) {
            int i = 0, n = s.length();

            // Skip whitespace
            while (i < n && s.charAt(i) == ' ') i++;
            if (i == n) return 0;

            // Handle sign
            int sign = 1;
            if (s.charAt(i) == '+' || s.charAt(i) == '-') {
                sign = (s.charAt(i) == '-') ? -1 : 1;
                i++;
            }

            // Collect digits into StringBuilder
            StringBuilder digits = new StringBuilder();
            while (i < n && Character.isDigit(s.charAt(i))) {
                digits.append(s.charAt(i));
                i++;
            }

            // No digits found
            if (digits.length() == 0) return 0;

            // Remove leading zeros
            String numStr = digits.toString().replaceFirst("^0+", "");
            if (numStr.isEmpty()) return 0;

            // Manual conversion with overflow check
            long result = 0;
            for (char c : numStr.toCharArray()) {
                result = result * 10 + (c - '0');
                if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
                if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
            }

            return sign * (int)result;
        }
    }

    // ============================================================
    // APPROACH 5: Single Pass with Bit Manipulation Tricks
    // ============================================================
    public static class Solution5 {
        public int myAtoi(String s) {
            int i = 0, n = s.length();
            int sign = 1;
            int result = 0;
            boolean signSeen = false;
            boolean digitSeen = false;

            while (i < n) {
                char c = s.charAt(i);

                if (c == ' ') {
                    if (signSeen || digitSeen) break; // Stop if we've started parsing
                } else if (c == '+' || c == '-') {
                    if (signSeen || digitSeen) break; // Sign already seen or digits started
                    sign = (c == '-') ? -1 : 1;
                    signSeen = true;
                } else if (Character.isDigit(c)) {
                    int digit = c - '0';
                    digitSeen = true;

                    // Overflow check using bit manipulation insight:
                    // MAX_VALUE = 0x7FFFFFFF = 2147483647
                    // If result > MAX_VALUE/10, overflow on *10
                    // If result == MAX_VALUE/10 and digit > 7, overflow on +digit
                    if (result > Integer.MAX_VALUE / 10 ||
                        (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                        return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                    }

                    result = result * 10 + digit;
                } else {
                    break; // Non-digit, non-space, non-sign character
                }

                i++;
            }

            return sign * result;
        }
    }

    // ============================================================
    // MAIN METHOD FOR TESTING ALL APPROACHES
    // ============================================================
    public static void main(String[] args) {
        String[] testCases = {
            "42",
            "   -042",
            "1337c0d3",
            "0-1",
            "words and 987",
            "",
            "   ",
            "+1",
            "-1",
            "2147483647",
            "2147483648",
            "-2147483648",
            "-2147483649",
            "   +0 123",
            "0000000000012345678",
            "-000000000000001",
            "+-12",
            "  0000000000012345678"
        };

        int[] expected = {
            42, -42, 1337, 0, 0, 0, 0, 1, -1,
            2147483647, 2147483647, -2147483648, -2147483648,
            0, 12345678, -1, 0, 12345678
        };

        Solution1 sol1 = new Solution1();
        Solution2 sol2 = new Solution2();
        Solution3 sol3 = new Solution3();
        Solution4 sol4 = new Solution4();
        Solution5 sol5 = new Solution5();

        System.out.println("Testing all 5 approaches:\n");
        System.out.printf("%-25s %8s %8s %8s %8s %8s %8s\n",
            "Input", "Exp", "Sol1", "Sol2", "Sol3", "Sol4", "Sol5");
        System.out.println("=".repeat(85));

        boolean allPass = true;
        for (int t = 0; t < testCases.length; t++) {
            String input = testCases[t];
            int exp = expected[t];

            int r1 = sol1.myAtoi(input);
            int r2 = sol2.myAtoi(input);
            int r3 = sol3.myAtoi(input);
            int r4 = sol4.myAtoi(input);
            int r5 = sol5.myAtoi(input);

            boolean pass = (r1 == exp && r2 == exp && r3 == exp && r4 == exp && r5 == exp);
            if (!pass) allPass = false;

            String display = "\"" + input + "\"";
            if (display.length() > 24) display = display.substring(0, 21) + "...";

            System.out.printf("%-25s %8d %8d %8d %8d %8d %8s\n",
                display, exp, r1, r2, r3, r4, pass ? "✓" : "✗");
        }

        System.out.println("\n" + "=".repeat(85));
        System.out.println(allPass ? "ALL TESTS PASSED!" : "SOME TESTS FAILED!");
    }
}