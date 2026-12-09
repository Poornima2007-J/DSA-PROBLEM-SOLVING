class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        if(s.length()==0){
            return 0;
        }
        int sign=1;
        int i=0;
        if(s.charAt(0)=='-'){
            sign=-1;
            i++;

        }
        else if(s.charAt(0)=='+'){
            i++;
        }

        long res=0;

        while(i<s.length()){
            char ch=s.charAt(i);
            if(ch<'0' || ch>'9'){
                break;
            }
            int digits=ch-'0';
            res=res*10+digits;

            if(sign==1 && res>Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }

            if(sign==-1 && -res<Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;

        }
        return (int) res*sign;
    }
   
}