class Solution {
    public int findMaxLength(int[] nums) {
        int prefixSum=0;
        int maxLen=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) prefixSum-=1;
            else prefixSum+=1;
            if(map.containsKey(prefixSum)){
                int len=i-map.get(prefixSum);
                maxLen=Math.max(maxLen,len);
            }
            else{
            map.put(prefixSum,i);
            }
        }
        return maxLen;
        
    }
}