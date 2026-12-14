class Solution {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n=s.length();
        int[] prefix=new int[n];
        int[] leftCandle=new int[n];
        int[] rightCandle=new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='*'){
                count++;
            }
            prefix[i]=count;

        }

        int prev=-1;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='|'){
                prev=i;
            }
            leftCandle[i]=prev;

        }

        int next=-1;
        for(int i=n-1;i>=0;i--){
            if(s.charAt(i)=='|'){
                next=i;
            }
          rightCandle[i]=next;

        }
         int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];

            int left = rightCandle[l]; 
            int right = leftCandle[r];

           
            if (left != -1 && right != -1 && left < right) {
                ans[i] = prefix[right] - prefix[left];
            } else {
                ans[i] = 0;
            }
        }

        return ans;
        
        
        
    }
}