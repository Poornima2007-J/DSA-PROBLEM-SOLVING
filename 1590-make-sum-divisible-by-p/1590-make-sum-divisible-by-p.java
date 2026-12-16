class Solution {
    public int minSubarray(int[] nums, int p) {
        HashMap<Integer,Integer> map=new HashMap<>();
        long totalSum=0;
        long prefixSum=0;
        int minLen=nums.length;
        for(int num:nums){
            totalSum+=num;
        }
        int target=(int) (totalSum%p);
        if(target==0) return 0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            prefixSum+=nums[i];
            int currentRem=(int) (prefixSum%p);
            int neededRem=(currentRem-target%p+p)%p;
            if(map.containsKey(neededRem)){
               minLen=Math.min(minLen,i-map.get(neededRem));
            }
            map.put(currentRem,i);
        }
        return minLen==nums.length ?-1:minLen;
        
    }
}