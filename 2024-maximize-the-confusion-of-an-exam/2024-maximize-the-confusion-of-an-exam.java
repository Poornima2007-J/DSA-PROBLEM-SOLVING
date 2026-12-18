class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int l = 0;
        int maxLen = 0;
        int countT = 0;
        int countF = 0;

        for (int r = 0; r < answerKey.length(); r++) {
            
            if (answerKey.charAt(r) == 'T') {
                countT++;
            } else {
                countF++;
            }

           
            
            while (Math.min(countT, countF) > k) {
                if (answerKey.charAt(l) == 'T') {
                    countT--;
                } else {
                    countF--;
                }
                l++;
            }

           
            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }
}
