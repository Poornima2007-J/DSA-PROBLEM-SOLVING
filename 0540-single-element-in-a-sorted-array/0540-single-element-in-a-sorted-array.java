public class Solution{
    public static int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        int low = 0;
        int high = n - 1;

        
        if (nums[0] == nums[n - 1]) {
            low = 1;
            high = n - 2;
        }

        while (low < high) {
            int mid = low + (high - low) / 2;

           
            if ((mid - low) % 2 == 1) {
                mid--;
            }

            if (nums[mid] == nums[mid + 1]) {
                low = mid + 2;
            } else {
                high = mid;    
            }
        }

        return nums[low];
    }
}