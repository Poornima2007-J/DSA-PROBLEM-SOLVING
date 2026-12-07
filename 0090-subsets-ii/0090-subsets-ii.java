class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
    
        backtrack(nums,0,new ArrayList<>(),ans);
        return ans;
        
    }
    static void backtrack(int[] nums,int i,List<Integer> curr,List<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[i]);
        backtrack(nums,i+1,curr,ans);
        curr.remove(curr.size()-1);

        while(i+1<nums.length && nums[i]==nums[i+1]){
            i++;
        }
        backtrack(nums,i+1,curr,ans);
        
    }
}