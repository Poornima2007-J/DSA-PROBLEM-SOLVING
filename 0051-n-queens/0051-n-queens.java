class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        backtrack(0,board,ans,n);
        return ans;
        
    }
    static void backtrack(int col,char[][] board,List<List<String>> ans,int n){
        if(col==n){
            List<String> res=new ArrayList<>();
            for(int i=0;i<n;i++){
            res.add(new String(board[i]));
            }
            ans.add(res);
            return;

        }

        for(int row=0;row<n;row++){
            if(isSafe(row,col,board,n)){
                board[row][col]='Q';
                backtrack(col+1,board,ans,n);
                board[row][col]='.';
            }
        }
    }

    static boolean isSafe(int row,int col,char[][] board,int n){

        //upper left diagonal
        int r=row,c=col;
        while(r>=0 && c>=0){
            if(board[r][c]=='Q'){
                return false;
            }
            r--;
            c--;

        }
        //staright left row
        r=row;
        c=col;
        while(c>=0){
            if(board[r][c]=='Q'){
                return false;
            }
            c--;
        }

        //lower left diagonal
        r=row;
        c=col;
        while(r<n && c>=0){
            if(board[r][c]=='Q'){
                return false;
            }
            r++;
            c--;
        }
        return true;

    }

}