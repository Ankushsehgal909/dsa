/**
 * LeetCode 9 - Palindrome Number
 * Given an integer x, return true if x is a palindrome, and false otherwise.
 */
public class PalindromeNumber {

    /**
     * Approach 1: String conversion - O(n) time, O(n) space
     */
    public boolean isPalindromeString(int x) {
        String s = String.valueOf(x);
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Approach 2: Reverse half of the number - O(log n) time, O(1) space
     * Reverse the second half and compare with first half
     */
    public boolean isPalindrome(int x) {
        // Negative numbers and numbers ending with 0 (except 0 itself) are not palindromes
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }

        // For even length: x == reversedHalf
        // For odd length: x == reversedHalf / 10 (middle digit doesn't matter)
        return x == reversedHalf || x == reversedHalf / 10;
    }

    /**
     * Approach 3: Full reversal - O(log n) time, O(1) space
     * Reverse entire number and compare (handles overflow with long)
     */
    public boolean isPalindromeFullReverse(int x) {
        if (x < 0) return false;

        long original = x;
        long reversed = 0;
        while (x > 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return original == reversed;
    }

    /**
     * Approach 4: Recursive - O(log n) time, O(log n) space
     */
    public boolean isPalindromeRecursive(int x) {
        if (x < 0) return false;
        return isPalindromeHelper(x, x);
    }

    private boolean isPalindromeHelper(int original, int x) {
        if (x == 0) return true;
        if (!isPalindromeHelper(original, x / 10)) return false;
        return (original % 10) == (x % 10);
    }

    public static void main(String[] args) {
        PalindromeNumber solution = new PalindromeNumber();
        System.out.println(solution.isPalindrome(121));    // true
        System.out.println(solution.isPalindrome(-121));   // false
        System.out.println(solution.isPalindrome(10));     // false
        System.out.println(solution.isPalindrome(12321));  // true
    }
}