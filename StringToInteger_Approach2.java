public class StringToInteger_Approach2 {

    // APPROACH 2: State Machine (Finite State Automaton)
    // Time: O(n), Space: O(1)
    // Explicit states for each parsing phase - more readable and extensible
    enum State { START, SIGN, NUMBER, END }

    public int myAtoi(String s) {
        State state = State.START;
        int sign = 1;
        long result = 0; // Use long for easier overflow detection

        for (char c : s.toCharArray()) {
            switch (state) {
                case START:
                    if (c == ' ') {
                        // Stay in START, skip whitespace
                    } else if (c == '+' || c == '-') {
                        sign = (c == '-') ? -1 : 1;
                        state = State.SIGN;
                    } else if (Character.isDigit(c)) {
                        result = c - '0';
                        state = State.NUMBER;
                    } else {
                        state = State.END; // Invalid character, stop parsing
                    }
                    break;

                case SIGN:
                    if (Character.isDigit(c)) {
                        result = c - '0';
                        state = State.NUMBER;
                    } else {
                        state = State.END; // Sign not followed by digit
                    }
                    break;

                case NUMBER:
                    if (Character.isDigit(c)) {
                        result = result * 10 + (c - '0');
                        // Check overflow using long comparison
                        if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
                        if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
                    } else {
                        state = State.END; // Non-digit terminates number
                    }
                    break;

                case END:
                    // Already finished parsing
                    break;
            }

            if (state == State.END) break;
        }

        return sign * (int)result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach2 solution = new StringToInteger_Approach2();

        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "+-12"};
        int[] expected = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 0};

        System.out.println("Approach 2: State Machine");
        for (int i = 0; i < tests.length; i++) {
            int result = solution.myAtoi(tests[i]);
            System.out.printf("Input: %-20s Output: %11d Expected: %11d %s\n",
                "\"" + tests[i] + "\"", result, expected[i], result == expected[i] ? "✓" : "✗");
        }
    }
}