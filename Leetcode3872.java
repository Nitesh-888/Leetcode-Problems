/**
 * Leetcode3872
 */
public class Leetcode3872 {
    public static int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int ans = 3;
        int prevLen = 0;  long prevDiff = Long.MAX_VALUE;
        int prev2Len = 0; long prev2Diff = Long.MAX_VALUE;
        int prev3Len = 0; long prev3Diff = Long.MAX_VALUE;

        int prev = nums[0];
        for (int i = 1; i < n; ) {
            int curr = nums[i];
            long diff = (long) curr - prev;
            int len = 2;
            int idx = i + 1;

            while (idx < n) {
                prev = curr;
                curr = nums[idx];
                if ((long) curr - prev == diff) {
                    len++;
                    idx++;
                } else {
                    break;
                }
            }

            // Current run spans [start, end] = [i - 1, idx - 1]
            int start = i - 1;
            int end = idx - 1;

            if ((end + 2 < n && (long) nums[end + 2] - nums[end] == 2L * diff) ||
                (start >= 2 && (long) nums[start] - nums[start - 2] == 2L * diff)) {
                ans = Math.max(ans, Math.min(len + 2, n));
            } else {
                ans = Math.max(ans, Math.min(len + 1, n));
            }

            if (start >= 2 && diff == prev3Diff && (long) nums[start] - nums[start - 2] == 2L * diff) {
                ans = Math.max(ans, prev3Len + 1 + len);
            }

            prev3Len = prev2Len; prev3Diff = prev2Diff;
            prev2Len = prevLen;  prev2Diff = prevDiff;
            prevLen = len;       prevDiff = diff;
            i = idx;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{1, 1,3,4};
        System.out.println(longestArithmetic(nums1));
    }
    
}