import java.util.regex.*;

public class StringToInteger_Approach7 {

    // APPROACH 7: Regex-based Token Extraction + Manual Conversion
    // Time: O(n), Space: O(n) for match
    // Uses regex to extract the valid number prefix, then converts manually

    public int myAtoi(String s) {
        // Pattern: optional whitespace, optional sign, digits
        // ^\\s*  - leading whitespace
        // [+-]?  - optional sign
        // (\\d+) - one or more digits (capture group)
        Pattern p = Pattern.compile("^\\s*[+-]?(\\d+)");
        Matcher m = p.matcher(s);

        if (!m.find()) return 0;

        String digits = m.group(1);  // The captured digits
        if (digits.isEmpty()) return 0;

        // Determine sign from original string
        int sign = 1;
        int firstNonSpace = 0;
        while (firstNonSpace < s.length() && s.charAt(firstNonSpace) == ' ') firstNonSpace++;
        if (firstNonSpace < s.length() && s.charAt(firstNonSpace) == '-') sign = -1;

        // Manual conversion with overflow check
        long result = 0;
        for (char c : digits.toCharArray()) {
            result = result * 10 + (c - '0');
            if (sign == 1 && result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign == -1 && -result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        }

        return sign * (int)result;
    }

    public static void main(String[] args) {
        StringToInteger_Approach7 sol = new StringToInteger_Approach7();
        String[] tests = {"42", "   -042", "1337c0d3", "0-1", "words and 987",
                          "2147483648", "-2147483649", "   +0 123", "+-12", "  00000123"};
        int[] exp = {42, -42, 1337, 0, 0, 2147483647, -2147483648, 0, 0, 123};

        System.out.println("Approach 7: Regex Extract + Manual Convert");
        for (int i = 0; i < tests.length; i++) {
            int r = sol.myAtoi(tests[i]);
            System.out.printf("%-20s %11d %11d %s\n", "\""+tests[i]+"\"", r, exp[i], r==exp[i]?"✓":"✗");
        }
    }
}