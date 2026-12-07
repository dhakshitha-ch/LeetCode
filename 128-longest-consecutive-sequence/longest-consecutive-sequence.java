import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Store all numbers
        for (int num : nums) {
            set.add(num);
        }

        int ans = 0;

        // Step 2: Find starting points
        for (int num : set) {

            if (!set.contains(num - 1)) {

                int count = 1;
                int current = num;

                // Step 3: Count consecutive numbers
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                ans = Math.max(ans, count);
            }
        }

        return ans;
    }
}