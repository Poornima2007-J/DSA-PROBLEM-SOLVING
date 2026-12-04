class Solution {
    public void sortColors(int[] nums) {
        int zeros = 0, ones = 0, twos = 0;

        // Pass 1: Count 0s, 1s, and 2s
        for (int num : nums) {
            if (num == 0) zeros++;
            else if (num == 1) ones++;
            else twos++;
        }

       
        int index = 0;
        while (zeros-- > 0) nums[index++] = 0;
        while (ones-- > 0)  nums[index++] = 1;
        while (twos-- > 0)  nums[index++] = 2;
    }
}
