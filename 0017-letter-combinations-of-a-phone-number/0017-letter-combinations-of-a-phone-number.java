class Solution {
    static String[] KEYPAD={
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
    };
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits==null || digits.length()==0){
            return ans;
        }
        backtrack(digits,0,new StringBuilder(),ans);
        return ans;

    }
    static void backtrack(String digits,int idx,StringBuilder curr,List<String> ans){
        if(idx==digits.length()){
            ans.add(curr.toString());
            return;
        }
        String letters=KEYPAD[digits.charAt(idx)-'0'];

        for(int i=0;i<letters.length();i++){
            curr.append(letters.charAt(i));
            backtrack(digits,idx+1,curr,ans);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}