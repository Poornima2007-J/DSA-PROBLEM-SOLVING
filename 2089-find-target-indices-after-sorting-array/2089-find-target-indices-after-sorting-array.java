import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> res = new ArrayList<>();
        Arrays.sort(nums);

        int first = findBound(nums, target, true);
        if (first == -1) {
            return res; // Target not found; return empty list
        }

        int last = findBound(nums, target, false);

        // Add every index from first to last in sorted order
        for (int i = first; i <= last; i++) {
            res.add(i);
        }
        return res;
    }

    private int findBound(int[] nums, int target, boolean isFirst) {
        int low = 0;
        int high = nums.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                ans = mid;
                if (isFirst) {
                    high = mid - 1; // Search left for first occurrence
                } else {
                    low = mid + 1;  // Search right for last occurrence
                }
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
}

