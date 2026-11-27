public class Solution {
    public int longestValidParentheses(String s) {
        int[] stack = new int[s.length() + 1];
        int top = 0;

        // Boundary before the start of the string
        stack[0] = -1;

        int longest = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack[++top] = i;
            } else {
                top--;

                if (top < 0) {
                    // Unmatched ')': reset the boundary
                    stack[++top] = i;
                } else {
                    longest = Math.max(longest, i - stack[top]);
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.longestValidParentheses("(()"));    // 2
        System.out.println(solution.longestValidParentheses(")()())"));  // 4
        System.out.println(solution.longestValidParentheses(""));       // 0
    }
}
