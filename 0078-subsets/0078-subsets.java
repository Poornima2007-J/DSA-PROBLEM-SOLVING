class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
         subsetseq(nums,0,new ArrayList<>(),ans);
         return ans;
    }
    static void subsetseq(int[] nums,int i,List<Integer> curr,List<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        //take the element
        curr.add(nums[i]);
        subsetseq(nums,i+1,curr,ans);

        //not take the element
        curr.remove(curr.size()-1);
        subsetseq(nums,i+1,curr,ans);


    }
}