class Solution {
    public int minStartValue(int[] nums) {
        int prefixSum=0;
        int minPrefix=0;
        for(int i=0;i<nums.length;i++){
            prefixSum+=nums[i];
            minPrefix=Math.min(prefixSum,minPrefix);
        }
        int startVal=1-minPrefix;
        return startVal;
        
    }
}