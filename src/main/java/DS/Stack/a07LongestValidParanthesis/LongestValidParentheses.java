package DS.Stack.a07LongestValidParanthesis;

import java.util.Stack;

public class LongestValidParentheses {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);                          // index just before a valid stretch
        int best = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);                   // waiting for a match
            } else {
                stack.pop();                     // match the latest '(' (or remove the bottom)
                if (stack.isEmpty()) {
                    stack.push(i);               // unmatched ')': new bottom
                } else {
                    best = Math.max(best, i - stack.peek());
                }
            }
        }
        return best;
    }
}