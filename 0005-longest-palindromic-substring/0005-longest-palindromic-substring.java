class Solution {
    public String longestPalindrome(String s) {
        String ans = "";
        int maxLen = 0;

        for (int l = 0; l < s.length(); l++) {
            for (int r = l; r < s.length(); r++) {
                if (isPalindrome(s, l, r) && (r - l + 1 > maxLen)) {
                    maxLen = r - l + 1;
                    ans = s.substring(l, r + 1);
                }
            }
        }
        return ans;
    }

    public boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
