class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); 
        Set<List<Integer>> ans = new HashSet<>();
        backtrack(candidates, 0, target, new ArrayList<>(), ans);
        return new ArrayList<>(ans);
    }

    static void backtrack(int[] candidates, int i, int target, List<Integer> curr, Set<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        if (i == candidates.length) {
            return;
        }
        if (candidates[i] <= target) {
            curr.add(candidates[i]);
            backtrack(candidates, i + 1, target - candidates[i], curr, ans);
            curr.remove(curr.size() - 1);
        }
        while (i + 1 < candidates.length && candidates[i] == candidates[i + 1]) {
            i++;
        }
        backtrack(candidates, i + 1, target, curr, ans);
    }
}
