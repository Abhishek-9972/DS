package DS.Intervals.a07DailyTemperatures;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];          // defaults to 0 = "no warmer day"
        Deque<Integer> stack = new ArrayDeque<>();   // indices of days still waiting

        for (int i = 0; i < n; i++) {
            // today is warmer than the waiting day on top → that day's wait is over
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prev = stack.pop();
                answer[prev] = i - prev;
            }
            stack.push(i);                  // today now waits for its own warmer day
        }
        return answer;                      // days left in the stack keep 0
    }
}

