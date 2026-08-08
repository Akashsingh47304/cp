import java.util.*;
class Solution {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] res = new long[n];

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        // step 1: store indices of each value
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        // step 2: process each group
        for (int key : map.keySet()) {
            ArrayList<Integer> list = map.get(key);
            int m = list.size();

            if (m == 1) {
                res[list.get(0)] = 0;
                continue;
            }

            long[] prefix = new long[m + 1];

            // build prefix sum of indices
            for (int i = 0; i < m; i++) {
                prefix[i + 1] = prefix[i] + list.get(i);
            }

            // this is special:
            for (int i = 0; i < m; i++) {
                // speacilally this part:
                long left = (long) i * list.get(i) - prefix[i];
                long right = (prefix[m] - prefix[i + 1]) - (long)(m - i - 1) * list.get(i);
                res[list.get(i)] = left + right;
            }
        }

        return res;
    }
}
