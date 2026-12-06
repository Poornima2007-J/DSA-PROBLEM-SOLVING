class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        
        List<List<Integer>> ans=new ArrayList<>();
        backtrack(candidates,0,target,new ArrayList<>(),ans);
        return ans;
    }
    static void backtrack(int[] candidates,int i,int target,List<Integer> curr,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==candidates.length){
            return;

        }
        if(candidates[i]<=target){
            curr.add(candidates[i]);
            backtrack(candidates,i,target-candidates[i],curr,ans);
            curr.remove(curr.size()-1);
        }
         backtrack(candidates,i+1,target,curr,ans);

    }
}