
import java.util.*;

class Solution {
    public int findLHS(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int maxLen = 0;

       
        for (int key : map.keySet()) {

            if (map.containsKey(key + 1)) {

                int len = map.get(key) + map.get(key + 1);

                maxLen = Math.max(maxLen, len);
            }
        }

        return maxLen;
    }
}
