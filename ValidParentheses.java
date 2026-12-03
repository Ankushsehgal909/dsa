import java.util.Stack;

/**
 * LeetCode 20 - Valid Parentheses
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
 */
public class ValidParentheses {

    /**
     * Approach 1: Stack - O(n) time, O(n) space
     * Push opening brackets, pop and match on closing brackets
     */
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (!isMatching(top, c)) return false;
            }
        }
        return stack.isEmpty();
    }

    private boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }

    /**
     * Approach 2: Stack with Map - O(n) time, O(n) space
     * Use HashMap for bracket pairs (cleaner)
     */
    public boolean isValidMap(String s) {
        Stack<Character> stack = new Stack<>();
        java.util.Map<Character, Character> pairs = new java.util.HashMap<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');

        for (char c : s.toCharArray()) {
            if (pairs.containsValue(c)) {
                stack.push(c);
            } else if (pairs.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != pairs.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * Approach 3: Array as Stack - O(n) time, O(n) space
     * Use char array as stack (faster than Stack class)
     */
    public boolean isValidArray(String s) {
        char[] stack = new char[s.length()];
        int top = -1;

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack[++top] = c;
            } else {
                if (top == -1) return false;
                char open = stack[top--];
                if (!isMatching(open, c)) return false;
            }
        }
        return top == -1;
    }

    /**
     * Approach 4: Counter for single type (if only parentheses) - O(n) time, O(1) space
     * Only works for single bracket type
     */
    public boolean isValidParenthesesOnly(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') count++;
            else if (c == ')') {
                if (count == 0) return false;
                count--;
            }
        }
        return count == 0;
    }

    public static void main(String[] args) {
        ValidParentheses solution = new ValidParentheses();
        System.out.println(solution.isValid("()"));        // true
        System.out.println(solution.isValid("()[]{}"));    // true
        System.out.println(solution.isValid("(]"));        // false
        System.out.println(solution.isValid("([)]"));      // false
        System.out.println(solution.isValid("{[]}"));      // true
    }
}