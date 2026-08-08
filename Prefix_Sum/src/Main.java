import java.util.*;

class Solution {
    public long maxSubarraySum(int[] nums, int k) {
        // Initialize prefix array with a very large value
        long[] prefix = new long[k];
        Arrays.fill(prefix, Long.MAX_VALUE);

        // Base case: a prefix of length 0 has a sum of 0
        prefix[0] = 0;

        long res = Long.MIN_VALUE;
        long total = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
            int length = i + 1;
            int prefixLen = length % k;

            // If we've seen this remainder before, calculate the potential max sum
            if (prefix[prefixLen] != Long.MAX_VALUE) {
                res = Math.max(res, total - prefix[prefixLen]);
            }

            // Update the minimum prefix sum for this remainder
            prefix[prefixLen] = Math.min(prefix[prefixLen], total);
        }

        return res;
    }
}