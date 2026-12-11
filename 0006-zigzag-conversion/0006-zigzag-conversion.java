class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1) return s;

        StringBuilder[] rows=new StringBuilder[numRows];
        for(int i=0;i<rows.length;i++){
            rows[i]=new StringBuilder();
        }

        int curr=0;
        int step=1;
        for(int i=0;i<s.length();i++){
            rows[curr].append(s.charAt(i));
            if(curr==0){
                step=1;
            }
            else if(curr==numRows-1){
                step=-1;
            }
            curr+=step;
        }

        StringBuilder res=new StringBuilder();
        for(int i=0;i<rows.length;i++){
            res.append(rows[i]);
        }
        return res.toString();
        
    }
}