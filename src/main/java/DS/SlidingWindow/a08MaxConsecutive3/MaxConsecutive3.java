package DS.SlidingWindow.a08MaxConsecutive3;

public class MaxConsecutive3 {
    public int longestOnes(int[] nums, int k) {
        int left = 0, zeros = 0, best = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;

            while (zeros > k) {              // too many zeros: shrink from the left
                if (nums[left] == 0) zeros--;
                left++;
            }

            best = Math.max(best, right - left + 1);
        }

        return best;
    }

    public int longestOnesCircular(int[] nums, int k) {
        int n = nums.length;
        int left = 0, zeros = 0, best = 0;

        for (int right = 0; right < 2 * n; right++) {        // go around twice
            if (nums[right % n] == 0) zeros++;

            while (zeros > k || right - left + 1 > n) {      // never longer than the array
                if (nums[left % n] == 0) zeros--;
                left++;
            }

            best = Math.max(best, right - left + 1);
        }

        return best;
    }
}
