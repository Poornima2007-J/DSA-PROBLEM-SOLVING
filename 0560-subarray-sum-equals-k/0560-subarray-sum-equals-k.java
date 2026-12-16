class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> pmap=new HashMap<>();
        int prefixSum=0;
        int count=0;
        pmap.put(0,1);
        for(int r=0;r<nums.length;r++){
               prefixSum+=nums[r];
               int required=prefixSum-k;
                if(pmap.containsKey(required)){
                    count+=pmap.get(required);
                }

                pmap.put(prefixSum,pmap.getOrDefault(prefixSum,0)+1);
        }
        return count;
        
    }
}