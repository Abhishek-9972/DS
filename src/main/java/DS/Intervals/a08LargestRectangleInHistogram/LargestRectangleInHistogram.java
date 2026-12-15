package DS.Intervals.a08LargestRectangleInHistogram;

import java.util.Stack;

/**
 * Time: O(n). Space: O(n).
 */
public class LargestRectangleInHistogram {

    public int largestRectangleArea(int[] heights) {
        int n = heights.length, max = 0;
        Stack<Integer> stack = new Stack<>();          // indices, heights increasing

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];         // fake 0-height bar flushes the stack
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                int width = i - left - 1;
                max = Math.max(max, height * width);
            }
            stack.push(i);
        }
        return max;
    }
}