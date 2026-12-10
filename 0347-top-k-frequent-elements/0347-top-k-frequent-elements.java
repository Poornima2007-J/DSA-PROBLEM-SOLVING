class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        
        List<Integer> ans=new ArrayList<>(map.keySet());
        ans.sort((a,b)->map.get(b)-map.get(a));

        int[] res=new int[k];
        for(int i=0;i<k;i++){
            res[i]=ans.get(i);
        }
        return res;
        
    }
}