class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        backtrack(s,0,new ArrayList<>(),ans);
        return ans;
        
    }
    static void backtrack(String s,int idx,List<String> curr,List<List<String>> ans){
        if(idx==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=idx;i<s.length();i++){
            if(ispalindrome(s,idx,i)){
            curr.add(s.substring(idx,i+1));
            backtrack(s,i+1,curr,ans);
            curr.remove(curr.size()-1);

            }
        }
    }

    static boolean ispalindrome(String s,int left,int right){
    while(left<right){
        if(s.charAt(left)!=s.charAt(right)){
            return false;
        }
        left++;
        right--;
        
    }
    return true;
    }
}